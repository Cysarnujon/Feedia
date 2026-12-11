package com.feedia.app

import android.app.Activity
import android.app.AlertDialog
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.Spinner
import android.widget.ArrayAdapter
import android.widget.TextView
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

class MainActivity : Activity() {
    private enum class Page { EXPLORE, LIBRARY, PROJECTS, PROFILE }
    private data class ProfileEntry(val id: String, val type: String, val evidence: String, val text: String)
    private data class Discovery(
        val id: String,
        val category: String,
        val type: String,
        val title: String,
        val description: String,
        val detail: String
    )

    private val ink = Color.rgb(39, 38, 35)
    private val muted = Color.rgb(128, 125, 117)
    private val paper = Color.rgb(247, 246, 243)
    private val accent = Color.rgb(142, 113, 87)
    private val line = Color.rgb(231, 228, 221)
    private val discoveries = listOf(
        Discovery("d1", "Descobertas", "CIÊNCIA", "A matemática escondida na música",
            "Ritmo, frequência e padrões mostram conexões entre matemática e som.",
            "Frequência descreve a repetição de uma onda sonora; ritmo organiza eventos no tempo. Explorar essas conexões ajuda a atravessar áreas do conhecimento."),
        Discovery("d2", "Descobertas", "TECNOLOGIA", "Como agentes de IA trabalham em equipe",
            "Sistemas especializados podem dividir tarefas e coordenar resultados.",
            "Uma arquitetura multiagente distribui atividades entre componentes especializados. Um coordenador acompanha o objetivo, integra resultados e aplica validações."),
        Discovery("d3", "Descobertas", "APRENDIZAGEM", "Aprender fazendo muda o conhecimento",
            "Experiências práticas ajudam a transformar informação em capacidade.",
            "Um ciclo de explicação, tentativa, feedback e revisão revela lacunas que o consumo passivo não mostra."),
        Discovery("c1", "Conteúdos", "GUIA", "Explore produção musical",
            "Um caminho inicial por ritmo, timbres, arranjo e mixagem.",
            "Comece identificando andamento, bateria, baixo, harmonia e melodia. Depois recrie um trecho curto e compare o resultado."),
        Discovery("c2", "Conteúdos", "MÉTODO", "Mapas de conhecimento",
            "Organize conceitos e conexões para enxergar além de uma lista.",
            "Um mapa representa conceitos como nós e relações nomeadas. As conexões precisam ter significado e contexto."),
        Discovery("p1", "Possibilidades", "EXPERIMENTO", "Crie seu primeiro beat",
            "Explore ritmo, organização sonora e criatividade em uma experiência pequena.",
            "Escolha um andamento, construa uma bateria de quatro compassos, adicione baixo e um elemento melódico. Exporte uma versão simples e registre o que aprendeu.")
    )

    private var page = Page.EXPLORE
    private var category = "Descobertas"
    private lateinit var root: LinearLayout
    private lateinit var content: LinearLayout
    private lateinit var search: EditText
    private var searchText = ""

    private val prefs by lazy { getSharedPreferences("feedia_personal", MODE_PRIVATE) }
    private fun savedIds(): MutableSet<String> = prefs.getStringSet("saved", emptySet())?.toMutableSet() ?: mutableSetOf()
    private fun projects(): MutableList<String> {
        val result = mutableListOf<String>()
        val json = runCatching { JSONArray(prefs.getString("projects", "[]")) }.getOrNull() ?: JSONArray()
        for (i in 0 until json.length()) result += json.optString(i)
        return result
    }

    private fun profileEntries(): MutableList<ProfileEntry> {
        val json = runCatching { JSONArray(prefs.getString("profile_entries", "[]")) }.getOrNull() ?: JSONArray()
        return MutableList(json.length()) { i ->
            val item = json.optJSONObject(i) ?: JSONObject()
            ProfileEntry(item.optString("id"), item.optString("type"), item.optString("evidence"), item.optString("text"))
        }
    }

    private fun saveProfileEntries(entries: List<ProfileEntry>) {
        val json = JSONArray()
        entries.forEach { entry ->
            json.put(JSONObject().put("id", entry.id).put("type", entry.type)
                .put("evidence", entry.evidence).put("text", entry.text))
        }
        prefs.edit().putString("profile_entries", json.toString()).apply()
    }

    private fun editProfileEntry(existing: ProfileEntry? = null) {
        val types = listOf("Interesse", "Conhecimento", "Habilidade", "Objetivo", "Experiência", "Dificuldade")
        val evidence = listOf("Informado por mim", "Demonstrado na prática", "Hipótese da IA")
        val panel = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(8), dp(20), 0)
        }
        val typeSpinner = Spinner(this).apply {
            adapter = ArrayAdapter(this@MainActivity, android.R.layout.simple_spinner_dropdown_item, types)
            setSelection(types.indexOf(existing?.type).coerceAtLeast(0))
        }
        val evidenceSpinner = Spinner(this).apply {
            adapter = ArrayAdapter(this@MainActivity, android.R.layout.simple_spinner_dropdown_item, evidence)
            setSelection(evidence.indexOf(existing?.evidence).coerceAtLeast(0))
        }
        val input = EditText(this).apply {
            hint = "Ex.: Quero aprender produção musical"
            setText(existing?.text.orEmpty())
            minLines = 2
            gravity = Gravity.TOP
        }
        panel.addView(label("TIPO DE INFORMAÇÃO", 9, muted, true))
        panel.addView(typeSpinner)
        panel.addView(space(8))
        panel.addView(label("ORIGEM", 9, muted, true))
        panel.addView(evidenceSpinner)
        panel.addView(space(8))
        panel.addView(label("DESCRIÇÃO", 9, muted, true))
        panel.addView(input)
        AlertDialog.Builder(this)
            .setTitle(if (existing == null) "Adicionar ao meu perfil" else "Editar informação")
            .setView(panel)
            .setNegativeButton("Cancelar", null)
            .setPositiveButton("Salvar") { _, _ ->
                val value = input.text.toString().trim()
                if (value.isNotEmpty()) {
                    val entries = profileEntries()
                    val updated = ProfileEntry(existing?.id ?: UUID.randomUUID().toString(),
                        types[typeSpinner.selectedItemPosition], evidence[evidenceSpinner.selectedItemPosition], value)
                    val index = entries.indexOfFirst { it.id == updated.id }
                    if (index >= 0) entries[index] = updated else entries.add(0, updated)
                    saveProfileEntries(entries)
                    renderContent()
                }
            }.show()
    }

    private fun deleteProfileEntry(entry: ProfileEntry) {
        saveProfileEntries(profileEntries().filterNot { it.id == entry.id })
        renderContent()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = paper
        window.navigationBarColor = paper
        window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR or View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR
        buildShell()
        render()
    }

    private fun buildShell() {
        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(paper)
            setPadding(dp(20), dp(12), dp(20), dp(8))
        }
        val header = LinearLayout(this).apply {
            gravity = Gravity.CENTER_VERTICAL
            orientation = LinearLayout.HORIZONTAL
            setPadding(0, dp(8), 0, dp(16))
        }
        header.addView(label("feedia", 25, ink, true), LinearLayout.LayoutParams(0, -2, 1f))
        header.addView(label("INTELIGÊNCIA PESSOAL", 9, muted, true))
        root.addView(header)

        search = EditText(this).apply {
            hint = "Pesquisar assuntos, habilidades, ideias..."
            textSize = 13f
            setSingleLine(true)
            setTextColor(ink)
            setHintTextColor(muted)
            setPadding(dp(14), 0, dp(14), 0)
            background = rounded(Color.WHITE, line, 12)
        }
        root.addView(search, LinearLayout.LayoutParams(-1, dp(48)).apply { bottomMargin = dp(12) })
        search.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                searchText = s?.toString().orEmpty()
                if (page == Page.EXPLORE) renderContent()
            }
            override fun afterTextChanged(s: Editable?) = Unit
        })

        val scroll = ScrollView(this).apply { clipToPadding = false }
        content = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(0, 0, 0, dp(18)) }
        scroll.addView(content)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))

        val nav = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setPadding(0, dp(8), 0, dp(4))
            background = rounded(Color.WHITE, line, 14)
        }
        listOf("Explorar", "Biblioteca", "Projetos", "Perfil").forEachIndexed { index, title ->
            nav.addView(Button(this).apply {
                text = title
                textSize = 10f
                isAllCaps = false
                setTextColor(ink)
                setBackgroundColor(Color.TRANSPARENT)
                setOnClickListener {
                    page = Page.values()[index]
                    search.visibility = if (page == Page.EXPLORE) View.VISIBLE else View.GONE
                    render()
                }
            }, LinearLayout.LayoutParams(0, dp(44), 1f))
        }
        root.addView(nav)
        setContentView(root)
    }

    private fun render() {
        search.visibility = if (page == Page.EXPLORE) View.VISIBLE else View.GONE
        renderContent()
    }

    private fun renderContent() {
        content.removeAllViews()
        when (page) {
            Page.EXPLORE -> renderExplore()
            Page.LIBRARY -> renderLibrary()
            Page.PROJECTS -> renderProjects()
            Page.PROFILE -> renderProfile()
        }
    }

    private fun renderExplore() {
        content.addView(label("SEU ESPAÇO DE DESCOBERTA", 9, accent, true))
        content.addView(title("O que podemos descobrir hoje?", 27))
        content.addView(body("Conhecimento abre caminhos. Explore ideias, encontre conexões e transforme curiosidade em possibilidades."))
        content.addView(space(18))
        val categories = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        listOf("Descobertas", "Conteúdos", "Possibilidades").forEach { name ->
            val b = Button(this).apply {
                text = name
                textSize = 10f
                isAllCaps = false
                setTextColor(if (category == name) Color.WHITE else ink)
                background = rounded(if (category == name) ink else Color.WHITE, line, 18)
                setOnClickListener { category = name; renderContent() }
            }
            categories.addView(b, LinearLayout.LayoutParams(0, dp(40), 1f).apply { marginEnd = dp(4) })
        }
        content.addView(categories)
        content.addView(space(18))
        val q = searchText.trim().lowercase()
        val results = discoveries.filter { it.category == category }.filter {
            q.isBlank() || (it.title + " " + it.description + " " + it.type).lowercase().contains(q)
        }
        content.addView(label("RECOMENDAÇÕES PARA SEU CRESCIMENTO", 9, muted, true))
        content.addView(space(8))
        if (results.isEmpty()) content.addView(body("Nenhum resultado. Experimente outra busca ou categoria."))
        results.forEach { content.addView(discoveryCard(it)) }
        content.addView(space(8))
        content.addView(body("Esta primeira versão usa conteúdos demonstrativos. O algoritmo personalizado será desenvolvido nas próximas etapas."))
    }

    private fun discoveryCard(item: Discovery): View {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(15), dp(16), dp(14))
            background = rounded(Color.WHITE, line, 14)
        }
        card.addView(label(item.type, 9, accent, true))
        card.addView(title(item.title, 18))
        card.addView(body(item.description))
        val actions = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL }
        actions.addView(Button(this).apply {
            text = "Explorar"
            isAllCaps = false
            textSize = 11f
            setTextColor(ink)
            setBackgroundColor(Color.TRANSPARENT)
            setOnClickListener {
                AlertDialog.Builder(this@MainActivity)
                    .setTitle(item.title)
                    .setMessage(item.detail)
                    .setPositiveButton("Entendi", null)
                    .show()
            }
        }, LinearLayout.LayoutParams(0, dp(42), 1f))
        actions.addView(Button(this).apply {
            text = if (savedIds().contains(item.id)) "Salvo ✓" else "＋ Salvar"
            isAllCaps = false
            textSize = 11f
            setTextColor(accent)
            setBackgroundColor(Color.TRANSPARENT)
            setOnClickListener {
                val ids = savedIds()
                if (!ids.add(item.id)) ids.remove(item.id)
                prefs.edit().putStringSet("saved", ids).apply()
                renderContent()
            }
        })
        card.addView(actions)
        return card.also { (it.layoutParams as? ViewGroup.MarginLayoutParams)?.bottomMargin = dp(10) }
            .apply { layoutParams = LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(10) } }
    }

    private fun renderLibrary() {
        content.addView(label("SEU CONHECIMENTO, ORGANIZADO", 9, accent, true))
        content.addView(title("Minha biblioteca", 27))
        content.addView(body("Descobertas que você escolheu guardar."))
        content.addView(space(14))
        val saved = discoveries.filter { savedIds().contains(it.id) }
        if (saved.isEmpty()) content.addView(body("Sua biblioteca está vazia. Explore e salve algo para começar."))
        saved.forEach { content.addView(discoveryCard(it)) }
    }

    private fun renderProjects() {
        content.addView(label("DA IDEIA À REALIZAÇÃO", 9, accent, true))
        content.addView(title("Seus projetos", 27))
        content.addView(body("Transforme curiosidade em experiências, criações e resultados."))
        content.addView(space(12))
        content.addView(Button(this).apply {
            text = "＋ Novo projeto"
            isAllCaps = false
            setTextColor(Color.WHITE)
            background = rounded(ink, ink, 10)
            setOnClickListener { createProject() }
        })
        content.addView(space(12))
        val all = projects()
        if (all.isEmpty()) content.addView(body("Nenhum projeto iniciado. Uma ideia pequena já é um bom começo."))
        all.forEach { name ->
            content.addView(body("◇  $name").apply {
                setPadding(dp(14), dp(16), dp(14), dp(16))
                background = rounded(Color.WHITE, line, 10)
            })
            content.addView(space(8))
        }
    }

    private fun createProject() {
        val input = EditText(this).apply { hint = "Nome da ideia ou projeto" }
        AlertDialog.Builder(this)
            .setTitle("Novo projeto")
            .setView(input)
            .setNegativeButton("Cancelar", null)
            .setPositiveButton("Criar") { _, _ ->
                val name = input.text.toString().trim()
                if (name.isNotEmpty()) {
                    val all = projects()
                    all.add(name)
                    val json = JSONArray().apply { all.forEach { put(it) } }
                    prefs.edit().putString("projects", json.toString()).apply()
                    renderContent()
                }
            }.show()
    }

    private fun renderProfile() {
        content.addView(label("SUA MEMÓRIA PESSOAL", 9, accent, true))
        content.addView(title("Meu potencial", 27))
        content.addView(body("Registre o que importa na sua evolução. Essas informações ajudam o Feedia a compreender seu contexto, sem definir limites sobre quem você pode se tornar."))
        content.addView(space(8))
        content.addView(Button(this).apply {
            text = "＋ Adicionar informação"
            isAllCaps = false
            setTextColor(Color.WHITE)
            background = rounded(ink, ink, 10)
            setOnClickListener { editProfileEntry() }
        })
        content.addView(space(14))
        val entries = profileEntries()
        if (entries.isEmpty()) {
            content.addView(body("Seu perfil ainda não tem informações. Você pode começar adicionando um interesse, uma habilidade ou um objetivo."))
        } else {
            content.addView(label("${entries.size} INFORMAÇÃO(ÕES) REGISTRADA(S)", 9, muted, true))
            entries.forEach { entry ->
                val card = LinearLayout(this).apply {
                    orientation = LinearLayout.VERTICAL
                    setPadding(dp(14), dp(12), dp(14), dp(10))
                    background = rounded(Color.WHITE, line, 12)
                }
                card.addView(label("${entry.type.uppercase()}  ·  ${entry.evidence.uppercase()}", 9, accent, true))
                card.addView(body(entry.text))
                val actions = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
                actions.addView(Button(this@MainActivity).apply {
                    text = "Editar"
                    isAllCaps = false
                    textSize = 11f
                    setTextColor(ink)
                    setBackgroundColor(Color.TRANSPARENT)
                    setOnClickListener { editProfileEntry(entry) }
                }, LinearLayout.LayoutParams(0, dp(40), 1f))
                actions.addView(Button(this@MainActivity).apply {
                    text = "Excluir"
                    isAllCaps = false
                    textSize = 11f
                    setTextColor(accent)
                    setBackgroundColor(Color.TRANSPARENT)
                    setOnClickListener {
                        AlertDialog.Builder(this@MainActivity)
                            .setTitle("Excluir informação?")
                            .setMessage("Essa informação será removida do perfil deste aparelho.")
                            .setNegativeButton("Cancelar", null)
                            .setPositiveButton("Excluir") { _, _ -> deleteProfileEntry(entry) }
                            .show()
                    }
                })
                card.addView(actions)
                content.addView(card, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(9) })
            }
        }
        content.addView(space(10))
        content.addView(body("Controle de origem: “Informado por mim” representa algo que você declarou; “Demonstrado na prática” registra uma capacidade observada; “Hipótese da IA” é uma possibilidade ainda não confirmada. Hipóteses não são fatos e não devem limitar suas escolhas."))
        content.addView(body("Por enquanto, os dados ficam armazenados localmente neste aparelho. Ainda não há conta, nuvem ou sincronização."))
    }

    private fun label(text: String, size: Int, color: Int, bold: Boolean) =
        TextView(this).apply {
            this.text = text
            textSize = size.toFloat()
            setTextColor(color)
            if (bold) setTypeface(typeface, Typeface.BOLD)
            setPadding(0, dp(3), 0, dp(5))
        }

    private fun title(text: String, size: Int) =
        TextView(this).apply {
            this.text = text
            textSize = size.toFloat()
            setTextColor(ink)
            setTypeface(Typeface.create("sans-serif-medium", Typeface.NORMAL))
            setPadding(0, dp(5), 0, dp(7))
        }

    private fun body(text: String) =
        TextView(this).apply {
            this.text = text
            textSize = 12f
            setTextColor(muted)
            setLineSpacing(dp(3).toFloat(), 1f)
            setPadding(0, dp(3), 0, dp(8))
        }

    private fun space(height: Int) = View(this).apply {
        layoutParams = LinearLayout.LayoutParams(1, dp(height))
    }

    private fun rounded(color: Int, stroke: Int, radius: Int) = GradientDrawable().apply {
        setColor(color)
        setCornerRadius(dp(radius).toFloat())
        setStroke(dp(1), stroke)
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}
