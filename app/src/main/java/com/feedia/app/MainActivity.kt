package com.feedia.app

import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.net.Uri
import android.graphics.Color
import android.graphics.Canvas
import android.graphics.Paint
import android.view.MotionEvent
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin
import kotlin.math.sqrt
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.Spinner
import android.widget.ArrayAdapter
import android.widget.TextView
import android.widget.Toast
import android.provider.OpenableColumns
import java.net.HttpURLConnection
import java.net.URL
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.Calendar

class MainActivity : Activity() {
    private enum class Page { EXPLORE, LIBRARY, PROJECTS, PROFILE, DETAIL, MAP }
    private data class ProfileEntry(val id: String, val type: String, val evidence: String, val text: String, val createdAt: Long)
    private data class ProjectStep(val id: String, val text: String, val done: Boolean)
    private data class ProjectFile(val id: String, val name: String, val uri: String, val addedAt: Long, val version: Int = 1)
    private data class ProjectHistory(val id: String, val text: String, val createdAt: Long)
    private data class Project(val id: String, val name: String, val createdAt: Long, val steps: MutableList<ProjectStep>, val files: MutableList<ProjectFile>, val history: MutableList<ProjectHistory>)
    private data class Discovery(
        val id: String,
        val category: String,
        val type: String,
        val title: String,
        val description: String,
        val detail: String,
        val sourceLabel: String,
        val sourceUrl: String
    )

    private val ink = Color.rgb(39, 38, 35)
    private val muted = Color.rgb(128, 125, 117)
    private val paper = Color.rgb(247, 246, 243)
    private val accent = Color.rgb(142, 113, 87)
    private val line = Color.rgb(231, 228, 221)
    private val discoveries = listOf(
        Discovery("d1", "Descobertas", "CIÊNCIA · ESPAÇO",
            "Um impacto mudou a órbita de um asteroide — e também a do par ao redor do Sol",
            "A missão DART não alterou apenas o movimento de Dimorphos em torno de Didymos. Uma análise publicada pela NASA em 2026 identificou uma pequena mudança também na órbita do sistema ao redor do Sol.",
            "Em 2022, a missão DART colidiu deliberadamente com Dimorphos, a pequena lua do asteroide Didymos. Estudos posteriores mediram alterações no movimento do par. Uma pesquisa divulgada pela NASA em março de 2026 encontrou também uma mudança de uma fração de segundo no período orbital do sistema ao redor do Sol.\n\nPor que isso importa: uma mudança minúscula pode ser relevante quando existe muito tempo para acumular seu efeito. Mas desviar um asteroide depende de fatores como tamanho, composição, trajetória e antecedência do alerta. A missão foi uma demonstração tecnológica, não uma solução universal pronta.",
            "NASA · 06 mar 2026", "https://www.nasa.gov/missions/dart/nasas-dart-mission-changed-orbit-of-asteroid-didymos-around-sun/"),
        Discovery("d2", "Descobertas", "ASTRONOMIA",
            "O que os gases de um planeta distante podem revelar?",
            "O telescópio James Webb identificou metano e dióxido de carbono na atmosfera do exoplaneta K2-18 b. Isso ajuda a investigar sua composição, mas não comprova vida.",
            "K2-18 b é um exoplaneta situado na chamada zona habitável de sua estrela. Observações do telescópio James Webb encontraram metano e dióxido de carbono em sua atmosfera. Esses dados são compatíveis com algumas hipóteses sobre um possível oceano sob uma atmosfera rica em hidrogênio.\n\nÉ importante separar evidência de interpretação: encontrar moléculas interessantes não significa detectar vida. A própria NASA descreve o cenário oceânico como uma possibilidade que precisa de mais investigação.",
            "NASA · 11 set 2023", "https://science.nasa.gov/universe/exoplanets/webb-discovers-methane-carbon-dioxide-in-atmosphere-of-k2-18-b/"),
        Discovery("d3", "Descobertas", "GEOCIÊNCIAS",
            "A escala de terremotos não cresce de maneira comum",
            "Na escala de magnitude, aumentar um número inteiro representa dez vezes mais amplitude medida no sismograma — não apenas um pouco mais.",
            "A magnitude é calculada a partir de registros instrumentais e usa uma escala logarítmica. Segundo o Serviço Geológico dos Estados Unidos (USGS), cada aumento de uma unidade inteira corresponde a dez vezes a amplitude medida no sismograma.\n\nMagnitude e intensidade não são a mesma coisa: magnitude descreve o tamanho do terremoto; intensidade descreve os efeitos e a vibração sentidos em determinado local. Um mesmo terremoto pode produzir intensidades diferentes em lugares diferentes.",
            "USGS · explicação técnica", "https://www.usgs.gov/programs/earthquake-hazards/earthquake-magnitude-energy-release-and-shaking-intensity"),
        Discovery("d4", "Descobertas", "TECNOLOGIA · CIÊNCIA",
            "A luz funciona como uma impressão digital química",
            "Ao separar a luz em comprimentos de onda, cientistas conseguem procurar padrões que indicam quais moléculas existem na atmosfera de um planeta.",
            "Cada tipo de molécula absorve determinadas faixas de luz. Quando a luz de uma estrela atravessa a atmosfera de um planeta em trânsito, parte dela é absorvida. O telescópio registra o espectro e os pesquisadores comparam as regiões de absorção com padrões conhecidos.\n\nEssa técnica, chamada espectroscopia de transmissão, permite estudar atmosferas muito distantes sem precisar enviar uma sonda até elas. Os resultados dependem da qualidade dos dados e de modelos científicos; não são uma fotografia direta da atmosfera.",
            "NASA · guia de espectroscopia", "https://science.nasa.gov/mission/webb/science-overview/science-explainers/how-will-webb-study-exoplanets/"),
        Discovery("c1", "Conteúdos", "APRENDIZAGEM · PESQUISA",
            "Testar a própria memória pode ensinar mais do que reler",
            "Uma revisão científica descreve como tentar recuperar uma informação da memória ajuda a retardar o esquecimento.",
            "A prática de recuperação é o esforço de lembrar uma informação sem consultar imediatamente o material. Em vez de reler o mesmo texto várias vezes, feche a página e tente explicar os pontos principais, responder perguntas ou reconstruir o raciocínio.\n\nUma revisão publicada na Annual Review of Psychology descreve evidências de que praticar a recuperação depois de aprender pode melhorar a capacidade de lembrar no futuro. Isso não significa que reler seja inútil: os métodos podem ser combinados, de acordo com o objetivo e o assunto.",
            "PubMed · revisão científica, 2021", "https://pubmed.ncbi.nlm.nih.gov/33006925/"),
        Discovery("c2", "Conteúdos", "MÉTODO DE ESTUDO",
            "Como transformar uma leitura em conhecimento recuperável",
            "Uma experiência de pesquisa comparou estudar elaborando mapas conceituais com praticar a recuperação do conteúdo.",
            "No estudo publicado na revista Science em 2011, participantes que praticaram recuperar informações apresentaram ganhos maiores de aprendizagem significativa do que participantes que fizeram estudo elaborativo com mapas conceituais naquela experiência.\n\nIsso não prova que mapas conceituais não funcionam. Mostra que organizar visualmente uma informação e conseguir recuperá-la da memória são atividades diferentes. Um bom método pode usar o mapa para estruturar relações e perguntas para verificar se você realmente consegue explicar essas relações sem olhar.",
            "Science · estudo acadêmico, 2011", "https://pubmed.ncbi.nlm.nih.gov/21252317/"),
        Discovery("c3", "Conteúdos", "ASTRONOMIA · EXPLICAÇÃO",
            "Como descobrir a composição de um mundo que não podemos visitar",
            "A NASA explica como o telescópio Webb compara a luz de uma estrela antes e durante a passagem de um exoplaneta.",
            "Primeiro, os instrumentos medem o espectro da estrela. Depois, quando o planeta passa diante dela, parte da luz atravessa sua atmosfera antes de chegar ao telescópio. Certos comprimentos de onda são absorvidos por moléculas presentes nessa atmosfera.\n\nAo comparar as medições, os pesquisadores procuram essas marcas. É uma inferência baseada em medições, referências laboratoriais e modelos, e não uma coleta direta de amostras do planeta.",
            "NASA · explicação do telescópio Webb", "https://science.nasa.gov/mission/webb/science-overview/science-explainers/spectroscopy-101-types-of-spectra-and-spectroscopy/"),
        Discovery("p1", "Possibilidades", "DESAFIO · CIÊNCIA",
            "Faça uma investigação com a missão DART",
            "Use os dados públicos da NASA para explicar o que mudou depois do impacto e quais perguntas ainda permanecem.",
            "Desafio prático:\n1. Leia a explicação da missão DART.\n2. Desenhe o sistema Didymos–Dimorphos antes e depois do impacto.\n3. Explique a diferença entre mudar a órbita de uma lua de asteroide e mudar a órbita do sistema ao redor do Sol.\n4. Escreva duas limitações que precisariam ser avaliadas antes de aplicar a técnica a outro asteroide.\n\nResultado esperado: uma página com desenho, explicação e fontes. Não é necessário conhecimento avançado de astronomia para começar.",
            "NASA · missão DART", "https://science.nasa.gov/planetary-defense-dart/"),
        Discovery("p2", "Possibilidades", "EXPERIMENTO · APRENDIZAGEM",
            "Teste se você realmente aprendeu um assunto",
            "Transforme um conteúdo que acabou de ler em três perguntas e tente respondê-las sem consultar o texto.",
            "Experimento de 10 minutos:\n1. Escolha um conteúdo da categoria Descobertas.\n2. Feche a explicação e escreva três perguntas sobre ela.\n3. Responda com suas próprias palavras, sem olhar.\n4. Confira a fonte e marque o que ficou faltando.\n5. Tente novamente em outro dia e observe o que consegue recuperar.\n\nO objetivo é medir compreensão e lembrança, não velocidade de leitura. A prática de recuperação tem apoio em pesquisas sobre memória e aprendizagem.",
            "PubMed · revisão sobre prática de recuperação", "https://pubmed.ncbi.nlm.nih.gov/33006925/"),
        Discovery("p3", "Possibilidades", "DESAFIO · PENSAMENTO CRÍTICO",
            "Separe fato, interpretação e hipótese",
            "Escolha uma notícia científica e identifique o que foi medido, o que os pesquisadores inferem e o que ainda não está comprovado.",
            "Use o caso do exoplaneta K2-18 b como exercício:\n• Fato observado: foram identificados sinais de metano e dióxido de carbono na atmosfera.\n• Interpretação: esses dados são compatíveis com alguns modelos de planeta com possível oceano.\n• O que não foi demonstrado: a existência de vida.\n\nMonte três colunas — Fato, Interpretação e Em aberto — e classifique cada afirmação do artigo. Esse exercício ajuda a ler ciência sem transformar uma hipótese em certeza.",
            "NASA · estudo de K2-18 b", "https://science.nasa.gov/universe/exoplanets/webb-discovers-methane-carbon-dioxide-in-atmosphere-of-k2-18-b/")
    )

    private data class KnowledgeMeta(val universe: String, val concepts: List<String>, val date: String, val confidence: String, val divergenceNote: String, val freshnessNote: String)
    private data class KnowledgeRelation(val fromId: String, val toId: String, val label: String)

    // Fundação da base de conhecimento (Etapa 4): universos, conceitos, data e confiança por conteúdo.
    private val knowledgeMeta = mapOf(
        "d1" to KnowledgeMeta("Ciência e Natureza", listOf("Órbita", "Defesa planetária", "Missão DART"), "06 mar 2026", "Alta", "A interpretação do efeito orbital segue em estudo; desviar um asteroide depende de tamanho, composição, trajetória e antecedência do alerta.", "Fonte de 06 mar 2026; reavaliar quando novas medições do sistema forem publicadas."),
        "d2" to KnowledgeMeta("Ciência e Natureza", listOf("Exoplanetas", "Atmosfera", "Telescópio Webb"), "11 set 2023", "Alta", "Moléculas detectadas são compatíveis com hipóteses (ex.: oceano sob atmosfera de hidrogênio), mas não comprovam vida.", "Fonte de 11 set 2023; campo em evolução — reavaliar novas observações do Webb."),
        "d3" to KnowledgeMeta("Ciência e Natureza", listOf("Sismologia", "Escala de magnitude"), "", "Alta", "Magnitude (tamanho instrumental) não é intensidade (efeitos no local); os dois conceitos não devem ser confundidos.", "Guia técnico do USGS sem data no título; verificar a versão atual na fonte."),
        "d4" to KnowledgeMeta("Ciência e Natureza", listOf("Espectroscopia", "Atmosferas", "Trânsito planetário"), "", "Alta", "Espectros são inferências a partir de modelos, não uma fotografia direta do planeta.", "Guia da NASA sem data registrada; verificar a versão atual na fonte."),
        "c1" to KnowledgeMeta("Aprendizagem", listOf("Prática de recuperação", "Memória", "Revisão científica"), "2021", "Alta", "A evidência apoia a prática de recuperação nos contextos estudados; reler também tem usos legítimos conforme o objetivo.", "Revisão de 2021; procurar revisões posteriores antes de tratar como consenso atual."),
        "c2" to KnowledgeMeta("Aprendizagem", listOf("Mapas conceituais", "Recuperação", "Estudo"), "2011", "Alta", "O resultado é de um estudo específico (2011) e não invalida mapas conceituais em geral.", "Estudo de 2011; a evidência sobre métodos de estudo pode ter avançado."),
        "c3" to KnowledgeMeta("Ciência e Natureza", listOf("Telescópio Webb", "Espectroscopia", "Exoplanetas"), "", "Alta", "O método depende de modelos atmosféricos; parte da luz é absorvida antes de chegar ao telescópio.", "Guia da NASA sem data registrada; verificar a versão atual na fonte."),
        "p1" to KnowledgeMeta("Ciência e Natureza", listOf("Missão DART", "Investigação", "Órbita"), "", "Média", "Desafio derivado da missão DART; os dados devem ser conferidos na fonte da NASA.", "Sem data própria; vale a fonte de 06 mar 2026 do item relacionado d1."),
        "p2" to KnowledgeMeta("Aprendizagem", listOf("Prática de recuperação", "Autoavaliação"), "", "Média", "Exercício derivado da revisão de 2021 (item c1); não é uma fonte nova.", "Sem data própria; acompanhar revisões posteriores sobre prática de recuperação."),
        "p3" to KnowledgeMeta("Aprendizagem", listOf("Fato vs hipótese", "Pensamento crítico", "Evidência"), "", "Média", "Exercício de leitura crítica sobre o caso K2-18 b; as hipóteses permanecem em aberto no item d2.", "Sem data própria; vale a fonte de 11 set 2023 do item relacionado d2."),
    )
    private val knowledgeRelations = listOf(
        KnowledgeRelation("d1", "p1", "mesmo assunto: missão DART"),
        KnowledgeRelation("d2", "c3", "mesmo instrumento: telescópio Webb"),
        KnowledgeRelation("d2", "d4", "tema: atmosferas e espectroscopia"),
        KnowledgeRelation("d2", "p3", "mesmo caso: K2-18 b"),
        KnowledgeRelation("c1", "c2", "evidência relacionada: aprendizagem"),
        KnowledgeRelation("c1", "p2", "prática relacionada: recuperação"),
        KnowledgeRelation("c3", "d4", "método: espectroscopia")
    )

    private fun editorialFlags(item: Discovery): List<String> {
        val meta = metaFor(item)
        val flags = mutableListOf<String>()
        if (meta.confidence != "Alta") flags += "Derivado/exercício — confira a fonte primária antes de reutilizar"
        if (meta.date.isBlank()) {
            flags += "Data não registrada — verifique a fonte"
        } else {
            val ano = meta.date.takeLast(4).toIntOrNull()
            if (ano != null && ano <= 2021) flags += "Fonte de $ano — procurar atualização antes de tratar como consenso"
        }
        val tituloNorm = normalizeText(item.title)
        val promessas = listOf("segredo", "chocante", "incrível", "garantido", "milagre", "nunca mais", "em segundos", "100%")
        if (promessas.any { tituloNorm.contains(normalizeText(it)) }) {
            flags += "Título com promessa forte — confira a evidência no texto"
        }
        return flags
    }

    private fun metaFor(item: Discovery): KnowledgeMeta =
        knowledgeMeta[item.id] ?: KnowledgeMeta("Geral", listOf(item.type), "", "Média", "Nenhuma divergência registrada nesta curadoria inicial.", "Sem data registrada; verifique diretamente na fonte.")

    private fun relationsFor(item: Discovery): List<Pair<Discovery, String>> =
        knowledgeRelations.filter { it.fromId == item.id || it.toId == item.id }.mapNotNull { rel ->
            discoveries.firstOrNull { it.id == if (rel.fromId == item.id) rel.toId else rel.fromId }?.let { it to rel.label }
        }

    private var page = Page.EXPLORE
    private var category = "Descobertas"
    private var universeFilter = "Todos"
    private var detailId: String? = null
    private var detailReturnPage: Page = Page.EXPLORE
    private lateinit var root: LinearLayout
    private lateinit var content: LinearLayout
    private lateinit var search: EditText
    private var searchText = ""

    private val prefs by lazy { getSharedPreferences("feedia_personal", MODE_PRIVATE) }
    private fun savedIds(): MutableSet<String> = prefs.getStringSet("saved", emptySet())?.toMutableSet() ?: mutableSetOf()
    private fun projects(): MutableList<Project> {
        val result = mutableListOf<Project>()
        val json = runCatching { JSONArray(prefs.getString("projects", "[]")) }.getOrNull() ?: JSONArray()
        for (i in 0 until json.length()) {
            val item = json.opt(i)
            if (item is String) {
                result += Project("legado-$i", item, 0L, mutableListOf(), mutableListOf(), mutableListOf())
            } else if (item is JSONObject) {
                val stepsJson = item.optJSONArray("steps") ?: JSONArray()
                val steps = MutableList(stepsJson.length()) { j ->
                    val s = stepsJson.optJSONObject(j) ?: JSONObject()
                    ProjectStep(s.optString("id").ifBlank { "passo-$i-$j" }, s.optString("text"), s.optBoolean("done"))
                }
                val filesJson = item.optJSONArray("files") ?: JSONArray()
                val files = MutableList(filesJson.length()) { j ->
                    val f = filesJson.optJSONObject(j) ?: JSONObject()
                    val nomeF = f.optString("name")
                    val versaoF = f.optInt("version", 0).takeIf { it > 0 } ?: (0 until j).count { filesJson.optJSONObject(it)?.optString("name") == nomeF } + 1
                    ProjectFile(f.optString("id").ifBlank { "arquivo-$i-$j" }, nomeF, f.optString("uri"), f.optLong("addedAt"), versaoF)
                }
                val historyJson = item.optJSONArray("history") ?: JSONArray()
                val history = MutableList(historyJson.length()) { j ->
                    val h = historyJson.optJSONObject(j) ?: JSONObject()
                    ProjectHistory(h.optString("id").ifBlank { "historico-$i-$j" }, h.optString("text"), h.optLong("createdAt"))
                }
                result += Project(item.optString("id").ifBlank { "projeto-$i" }, item.optString("name"), item.optLong("createdAt"), steps, files, history)
            }
        }
        return result
    }

    private fun projectsJson(list: List<Project>): JSONArray {
        val json = JSONArray()
        list.forEach { p ->
            val steps = JSONArray()
            p.steps.forEach { s -> steps.put(JSONObject().put("id", s.id).put("text", s.text).put("done", s.done)) }
            val files = JSONArray()
            p.files.forEach { f -> files.put(JSONObject().put("id", f.id).put("name", f.name).put("uri", f.uri).put("addedAt", f.addedAt).put("version", f.version)) }
            val history = JSONArray()
            p.history.forEach { h -> history.put(JSONObject().put("id", h.id).put("text", h.text).put("createdAt", h.createdAt)) }
            json.put(JSONObject().put("id", p.id).put("name", p.name).put("createdAt", p.createdAt).put("steps", steps).put("files", files).put("history", history))
        }
        return json
    }

    private fun saveProjects(list: List<Project>) {
        prefs.edit().putString("projects", projectsJson(list).toString()).apply()
    }

    private fun profileEntries(): MutableList<ProfileEntry> {
        val json = runCatching { JSONArray(prefs.getString("profile_entries", "[]")) }.getOrNull() ?: JSONArray()
        return MutableList(json.length()) { i ->
            val item = json.optJSONObject(i) ?: JSONObject()
            ProfileEntry(item.optString("id"), item.optString("type"), item.optString("evidence"), item.optString("text"), item.optLong("createdAt"))
        }
    }

    private fun saveProfileEntries(entries: List<ProfileEntry>) {
        val json = JSONArray()
        entries.forEach { entry ->
            json.put(JSONObject().put("id", entry.id).put("type", entry.type)
                .put("evidence", entry.evidence).put("text", entry.text).put("createdAt", entry.createdAt))
        }
        prefs.edit().putString("profile_entries", json.toString()).apply()
    }

    private data class LabAttempt(val id: String, val discoveryId: String, val discoveryTitle: String, val text: String, val createdAt: Long)

    private fun labAttempts(): MutableList<LabAttempt> {
        val json = runCatching { JSONArray(prefs.getString("lab_attempts", "[]")) }.getOrNull() ?: JSONArray()
        return MutableList(json.length()) { i ->
            val item = json.optJSONObject(i) ?: JSONObject()
            LabAttempt(item.optString("id"), item.optString("discoveryId"), item.optString("title"), item.optString("text"), item.optLong("createdAt"))
        }
    }

    private fun labAttemptsJson(attempts: List<LabAttempt>): JSONArray {
        val json = JSONArray()
        attempts.forEach { a ->
            json.put(JSONObject().put("id", a.id).put("discoveryId", a.discoveryId).put("title", a.discoveryTitle)
                .put("text", a.text).put("createdAt", a.createdAt))
        }
        return json
    }

    private fun saveLabAttempts(attempts: List<LabAttempt>) {
        prefs.edit().putString("lab_attempts", labAttemptsJson(attempts).toString()).apply()
    }

    private fun registerLabAttempt(item: Discovery) {
        val input = EditText(this).apply {
            hint = "O que você fez, aprendeu ou concluiu neste experimento?"
            minLines = 3
            gravity = Gravity.TOP
        }
        AlertDialog.Builder(this)
            .setTitle("Registrar tentativa")
            .setMessage(item.title)
            .setView(input)
            .setNegativeButton("Cancelar", null)
            .setPositiveButton("Registrar") { _, _ ->
                val value = input.text.toString().trim()
                if (value.isNotEmpty()) {
                    val attempts = labAttempts()
                    attempts.add(0, LabAttempt(UUID.randomUUID().toString(), item.id, item.title, value, System.currentTimeMillis()))
                    saveLabAttempts(attempts)
                    renderContent()
                }
            }.show()
    }

    private fun openPartnerDialog(att: LabAttempt) {
        val descoberta = discoveries.firstOrNull { it.id == att.discoveryId }
        val panel = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(8), dp(20), 0)
        }
        panel.addView(body("Tentativa: ${att.text}"))
        if (descoberta != null) panel.addView(body("Referência: ${descoberta.title} (${descoberta.sourceLabel})"))
        val input = EditText(this).apply {
            hint = "Pergunte algo sobre sua tentativa..."
            minLines = 2
            gravity = Gravity.TOP
        }
        panel.addView(input)
        val resposta = body("")
        panel.addView(resposta)
        val historico = StringBuilder()
        val dialog = AlertDialog.Builder(this)
            .setTitle("Parceira — Laboratório")
            .setView(panel)
            .setNegativeButton("Fechar", null)
            .setPositiveButton("Enviar", null)
            .create()
        dialog.show()
        val btn = dialog.getButton(AlertDialog.BUTTON_POSITIVE)
        btn.setOnClickListener {
            val pergunta = input.text.toString().trim()
            if (pergunta.isEmpty()) {
                Toast.makeText(this@MainActivity, "Digite uma pergunta primeiro.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val url = aiUrl()
            if (url.isBlank()) {
                resposta.text = "Configure o endereço do Ollama no Perfil → IA Local e salve."
                return@setOnClickListener
            }
            btn.isEnabled = false
            resposta.text = "Parceira pensando..."
            historico.append("\nUsuário: ").append(pergunta)
            val contexto = descoberta?.let { "Conteúdo de referência:\nTítulo: ${it.title}\nFonte: ${it.sourceLabel}\n\n${it.detail}\n\n" } ?: ""
            val usuario = contexto + "Tentativa registrada:\n${att.text}\n\nConversa até aqui:$historico\n\nResponda à última fala do usuário."
            Thread {
                try {
                    val resp = askOllamaPrompt(
                        url, aiModel(),
                        "Você é a parceira de conversa do Laboratório do Feedia. Converse sobre a tentativa e o conteúdo de referência fornecidos, em português, curto e acolhedor, fazendo perguntas reflexivas quando útil. Não invente resultados que não estejam na tentativa nem no conteúdo. Não decida pelo usuário: ajude-o a pensar e escolher o próximo passo.",
                        usuario
                    )
                    runOnUiThread {
                        historico.append("\nParceira: ").append(resp)
                        resposta.text = resp
                        btn.isEnabled = true
                    }
                } catch (e: Exception) {
                    runOnUiThread {
                        resposta.text = "Não consegui falar com o Ollama do PC: ${e.message}"
                        btn.isEnabled = true
                    }
                }
            }.start()
        }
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
                        types[typeSpinner.selectedItemPosition], evidence[evidenceSpinner.selectedItemPosition], value,
                        existing?.createdAt ?: System.currentTimeMillis())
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

    private var pendingFileProjectId: String? = null

    private fun displayNameFor(uri: Uri): String? {
        var nome: String? = null
        contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { cursor ->
            if (cursor.moveToFirst()) {
                val idx = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                if (idx >= 0) nome = cursor.getString(idx)
            }
        }
        return nome
    }

    private fun applyBackup(root: JSONObject) {
        val ed = prefs.edit().clear()
        val perfil = root.optJSONArray("perfil")
        if (perfil != null) ed.putString("profile_entries", perfil.toString())
        val biblioteca = root.optJSONArray("biblioteca")
        val ids = mutableSetOf<String>()
        if (biblioteca != null) {
            for (i in 0 until biblioteca.length()) {
                val v = biblioteca.optString(i)
                if (v.isNotBlank()) ids.add(v)
            }
        }
        ed.putStringSet("saved", ids)
        val projetos = root.optJSONArray("projetos")
        if (projetos != null) ed.putString("projects", projetos.toString())
        val tentativas = root.optJSONArray("tentativas")
        if (tentativas != null) ed.putString("lab_attempts", tentativas.toString())
        fun idsDe(chaveExport: String, chavePrefs: String) {
            val a = root.optJSONArray(chaveExport) ?: return
            val s = mutableSetOf<String>()
            for (i in 0 until a.length()) {
                val v = a.optString(i)
                if (v.isNotBlank()) s.add(v)
            }
            ed.putStringSet(chavePrefs, s)
        }
        idsDe("uteis", "useful")
        idsDe("ignoradas", "dismissed")
        ed.apply()
    }

    private fun confirmImport(uri: Uri) {
        val texto = try {
            contentResolver.openInputStream(uri)?.readBytes()?.let { String(it, Charsets.UTF_8) } ?: ""
        } catch (e: Exception) {
            ""
        }
        val root = try { JSONObject(texto) } catch (e: Exception) { null }
        if (root == null || (!root.has("perfil") && !root.has("projetos"))) {
            Toast.makeText(this, "Arquivo não é um backup do Feedia.", Toast.LENGTH_LONG).show()
            return
        }
        val nPerfil = root.optJSONArray("perfil")?.length() ?: 0
        val nBiblioteca = root.optJSONArray("biblioteca")?.length() ?: 0
        val nProjetos = root.optJSONArray("projetos")?.length() ?: 0
        val nTentativas = root.optJSONArray("tentativas")?.length() ?: 0
        AlertDialog.Builder(this)
            .setTitle("Restaurar backup?")
            .setMessage("Backup encontrado:\nPerfil: $nPerfil\nBiblioteca: $nBiblioteca\nProjetos: $nProjetos\nTentativas: $nTentativas\n\nRestaurar substitui perfil, biblioteca, projetos e tentativas atuais deste aparelho.")
            .setNegativeButton("Cancelar", null)
            .setPositiveButton("Restaurar") { _, _ ->
                applyBackup(root)
                renderContent()
                Toast.makeText(this@MainActivity, "Backup restaurado.", Toast.LENGTH_SHORT).show()
            }
            .show()
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 4108) {
            if (resultCode == RESULT_OK) {
                val uri = data?.data
                if (uri != null) confirmImport(uri)
            }
            return
        }
        if (requestCode != 4107) return
        val projectId = pendingFileProjectId
        pendingFileProjectId = null
        if (resultCode != RESULT_OK || projectId == null) return
        val uri = data?.data ?: return
        try {
            contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)
        } catch (e: Exception) {
        }
        val nome = displayNameFor(uri) ?: uri.lastPathSegment ?: "Arquivo"
        val atual = projects()
        val alvo = atual.firstOrNull { it.id == projectId } ?: return
        val versao = alvo.files.count { it.name == nome } + 1
        val nomeExibicao = if (versao > 1) "$nome (v$versao)" else nome
        alvo.files.add(ProjectFile(UUID.randomUUID().toString(), nome, uri.toString(), System.currentTimeMillis(), versao))
        alvo.history.add(ProjectHistory(UUID.randomUUID().toString(), "Arquivo anexado: $nomeExibicao", System.currentTimeMillis()))
        saveProjects(atual)
        renderContent()
    }

    private fun persistUiState() {
        prefs.edit()
            .putString("ui_page", page.name)
            .putString("ui_category", category)
            .putString("ui_universe", universeFilter)
            .apply()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val paginaSalva = runCatching { Page.valueOf(prefs.getString("ui_page", Page.EXPLORE.name) ?: Page.EXPLORE.name) }.getOrDefault(Page.EXPLORE)
        page = if (paginaSalva == Page.DETAIL) Page.EXPLORE else paginaSalva
        val categoriaSalva = prefs.getString("ui_category", category) ?: category
        if (categoriaSalva in listOf("Descobertas", "Conteúdos", "Possibilidades")) category = categoriaSalva
        val universoSalvo = prefs.getString("ui_universe", "Todos") ?: "Todos"
        universeFilter = if (universoSalvo == "Todos" || discoveries.any { metaFor(it).universe == universoSalvo }) universoSalvo else "Todos"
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
            // Android 15 applies edge-to-edge to apps targeting API 35.
            // Add system-bar insets to the root padding so app content stays
            // below the status bar and above the Android navigation controls.
            setOnApplyWindowInsetsListener { view, insets ->
                view.setPadding(
                    dp(20),
                    dp(12) + insets.systemWindowInsetTop,
                    dp(20),
                    dp(8) + insets.systemWindowInsetBottom
                )
                insets
            }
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
        listOf("Explorar" to Page.EXPLORE, "Biblioteca" to Page.LIBRARY, "Mapa" to Page.MAP, "Projetos" to Page.PROJECTS, "Perfil" to Page.PROFILE).forEach { (title, tabPage) ->
            nav.addView(Button(this).apply {
                text = title
                textSize = 10f
                isAllCaps = false
                setTextColor(ink)
                setBackgroundColor(Color.TRANSPARENT)
                setOnClickListener {
                    page = tabPage
                    persistUiState()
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
            Page.DETAIL -> renderDetail()
            Page.MAP -> renderMap()
        }
    }

    private data class Recommendation(val item: Discovery, val score: Int, val reasons: List<String>)

    private fun usefulIds(): MutableSet<String> = prefs.getStringSet("useful", emptySet())?.toMutableSet() ?: mutableSetOf()
    private fun dismissedIds(): MutableSet<String> = prefs.getStringSet("dismissed", emptySet())?.toMutableSet() ?: mutableSetOf()

    private fun normalizeText(s: String): String =
        java.text.Normalizer.normalize(s, java.text.Normalizer.Form.NFD).replace(Regex("\\p{Mn}+"), "").lowercase()

    private fun recommendations(): List<Recommendation> {
        val saved = discoveries.filter { savedIds().contains(it.id) }
        val usefulSet = usefulIds()
        val useful = discoveries.filter { usefulSet.contains(it.id) }
        val dismissed = dismissedIds()
        val perfil = profileEntries()
        if (saved.isEmpty() && perfil.isEmpty() && useful.isEmpty()) return emptyList()
        val savedUniverses = saved.map { metaFor(it).universe }.toSet()
        val savedConcepts = saved.flatMap { metaFor(it).concepts }.map { normalizeText(it) }.toSet()
        val usefulUniverses = useful.map { metaFor(it).universe }.toSet()
        val usefulConcepts = useful.flatMap { metaFor(it).concepts }.map { normalizeText(it) }.toSet()
        val savedIdsSet = saved.map { it.id }.toSet()
        val attemptDiscoveryIds = labAttempts().map { it.discoveryId }.toSet()
        val resultado = mutableListOf<Recommendation>()
        discoveries.forEach { item ->
            if (savedIdsSet.contains(item.id) || dismissed.contains(item.id)) return@forEach
            val meta = metaFor(item)
            var score = 0
            val reasons = mutableListOf<String>()
            if (savedUniverses.contains(meta.universe)) {
                score += 3
                reasons += "Você já salvou conteúdos em ${meta.universe}"
            }
            val commonSaved = meta.concepts.filter { savedConcepts.contains(normalizeText(it)) }
            if (commonSaved.isNotEmpty()) {
                score += minOf(6, commonSaved.size * 2)
                reasons += "Conceitos em comum com sua biblioteca: " + commonSaved.joinToString(", ")
            }
            if (!usefulSet.contains(item.id) && usefulUniverses.contains(meta.universe)) {
                score += 2
                reasons += "Universo de algo que você marcou como útil"
            }
            val commonUseful = meta.concepts.filter { usefulConcepts.contains(normalizeText(it)) }
            if (!usefulSet.contains(item.id) && commonUseful.isNotEmpty()) {
                score += 2
                reasons += "Conceitos de algo que você marcou como útil: " + commonUseful.joinToString(", ")
            }
            val hay = normalizeText(item.title + " " + item.description + " " + item.detail + " " + item.type + " " + meta.concepts.joinToString(" "))
            perfil.forEach { entry ->
                val tokens = normalizeText(entry.text).split(Regex("[^a-z0-9]+")).filter { it.length >= 4 }.distinct()
                if (tokens.any { hay.contains(it) }) {
                    score += when (entry.type) {
                        "Interesse", "Objetivo" -> 3
                        "Conhecimento", "Habilidade" -> 2
                        else -> 1
                    }
                    reasons += "Relacionado ao seu ${entry.type.lowercase()}: ${entry.text.take(60)}"
                }
            }
            val relSalva = relationsFor(item).firstOrNull { savedIdsSet.contains(it.first.id) }
            if (relSalva != null) {
                score += 2
                reasons += "Relacionado a algo que você salvou: ${relSalva.first.title}"
            }
            val relTentativa = relationsFor(item).firstOrNull { attemptDiscoveryIds.contains(it.first.id) }
            if (relTentativa != null) {
                score += 2
                reasons += "Relacionado ao seu experimento em: ${relTentativa.first.title}"
            }
            if (meta.confidence == "Alta") {
                score += 1
                reasons += "Fonte primária/oficial (confiança alta)"
            }
            if (!savedUniverses.contains(meta.universe) && score > 0) {
                score += 1
                reasons += "Universo novo na sua biblioteca (descoberta inesperada)"
            }
            if (score > 0) resultado += Recommendation(item, score, reasons.distinct())
        }
        return resultado.sortedWith(
            compareByDescending<Recommendation> { it.score }
                .thenBy { if (metaFor(it.item).confidence == "Alta") 0 else 1 }
                .thenBy { it.item.title }
        ).take(5)
    }

    private fun renderExplore() {
        val hora = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        val saudacao = when (hora) {
            in 5..11 -> "Bom dia"
            in 12..17 -> "Boa tarde"
            else -> "Boa noite"
        }
        content.addView(label("SEU ESPAÇO DE DESCOBERTA", 9, accent, true))
        content.addView(title("$saudacao. O que podemos descobrir hoje?", 25))
        content.addView(body(if (profileEntries().isNotEmpty() || savedIds().isNotEmpty()) "Selecionado para você a partir do seu perfil e da sua biblioteca — com os motivos mostrados logo abaixo." else "Conhecimento abre caminhos. Explore ideias, encontre conexões e transforme curiosidade em possibilidades."))
        content.addView(label("CURADORIA INICIAL · FONTES PÚBLICAS E VERIFICÁVEIS", 9, muted, true))
        content.addView(space(14))
        val ultimaTentativa = labAttempts().maxByOrNull { it.createdAt }
        val projetoAtivo = projects().filter { p -> p.steps.isEmpty() || p.steps.any { !it.done } }.maxByOrNull { it.createdAt }
        if (ultimaTentativa != null || projetoAtivo != null) {
            content.addView(label("CONTINUE DE ONDE PAROU", 9, accent, true))
            if (ultimaTentativa != null) {
                val desc = discoveries.firstOrNull { it.id == ultimaTentativa.discoveryId }
                if (desc != null) {
                    val fmtContinue = SimpleDateFormat("dd/MM/yyyy", Locale("pt", "BR"))
                    content.addView(body("Sua última tentativa (${fmtContinue.format(Date(ultimaTentativa.createdAt))}): ${desc.title}"))
                    content.addView(Button(this).apply {
                        text = "Continuar esse conteúdo"
                        isAllCaps = false
                        setTextColor(accent)
                        setBackgroundColor(Color.TRANSPARENT)
                        setOnClickListener { openDetail(desc) }
                    })
                }
            }
            if (projetoAtivo != null) {
                content.addView(body("Projeto em andamento: ${projetoAtivo.name} — ${projetoAtivo.steps.count { it.done }} de ${projetoAtivo.steps.size} etapas concluídas"))
                content.addView(Button(this).apply {
                    text = "Abrir projetos"
                    isAllCaps = false
                    setTextColor(accent)
                    setBackgroundColor(Color.TRANSPARENT)
                    setOnClickListener { page = Page.PROJECTS; render() }
                })
            }
            content.addView(space(10))
        }
        val calNow = Calendar.getInstance()
        val destaque = discoveries[(calNow.get(Calendar.DAY_OF_YEAR) + calNow.get(Calendar.YEAR) * 7) % discoveries.size]
        content.addView(label("DESTAQUE DE HOJE", 9, accent, true))
        content.addView(discoveryCard(destaque))
        content.addView(space(18))
        val categories = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        listOf("Descobertas", "Conteúdos", "Possibilidades").forEach { name ->
            val b = Button(this).apply {
                text = name
                textSize = 10f
                isAllCaps = false
                setTextColor(if (category == name) Color.WHITE else ink)
                background = rounded(if (category == name) ink else Color.WHITE, line, 18)
                setOnClickListener { category = name; persistUiState(); renderContent() }
            }
            categories.addView(b, LinearLayout.LayoutParams(0, dp(40), 1f).apply { marginEnd = dp(4) })
        }
        content.addView(categories)
        content.addView(space(10))
        val universeRow = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        (listOf("Todos") + discoveries.map { metaFor(it).universe }.distinct().sorted()).forEach { name ->
            val b = Button(this).apply {
                text = name
                textSize = 10f
                isAllCaps = false
                setTextColor(if (universeFilter == name) Color.WHITE else ink)
                background = rounded(if (universeFilter == name) ink else Color.WHITE, line, 18)
                setOnClickListener { universeFilter = name; persistUiState(); renderContent() }
            }
            universeRow.addView(b, LinearLayout.LayoutParams(0, dp(40), 1f).apply { marginEnd = dp(4) })
        }
        content.addView(universeRow)
        content.addView(space(18))
        }
        val q = searchText.trim().lowercase()
        val buscando = q.isNotBlank()
        val baseBusca = if (buscando) discoveries.filter { universeFilter == "Todos" || metaFor(it).universe == universeFilter } else discoveries.filter { it.category == category }
        val results = baseBusca.filter { it.id != destaque.id }.filter {
            q.isBlank() || (it.title + " " + it.description + " " + it.type + " " + metaFor(it).universe + " " + metaFor(it).concepts.joinToString(" ")).lowercase().contains(q)
        }
        if (searchText.isBlank()) {
        content.addView(space(14))
        content.addView(label("RECOMENDAÇÕES PARA VOCÊ", 9, accent, true))
        content.addView(body("Locais e explicáveis: cada recomendação mostra o motivo (seu perfil, sua biblioteca, seus experimentos ou uma fonte confiável), sem IA na nuvem."))
        val recs = recommendations()
        if (recs.isEmpty()) {
            content.addView(body("Adicione interesses no Perfil ou salve conteúdos na biblioteca para receber recomendações."))
        } else {
            recs.forEach { rec ->
                content.addView(body("Por quê: " + rec.reasons.joinToString(" · ")))
                content.addView(discoveryCard(rec.item))
                if (usefulIds().contains(rec.item.id)) content.addView(body("Marcado como útil ✓"))
                val fb = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
                fb.addView(Button(this@MainActivity).apply {
                    text = "Útil"
                    isAllCaps = false
                    textSize = 11f
                    setTextColor(ink)
                    setBackgroundColor(Color.TRANSPARENT)
                    setOnClickListener {
                        val ids = usefulIds()
                        ids.add(rec.item.id)
                        prefs.edit().putStringSet("useful", ids).apply()
                        renderContent()
                    }
                }, LinearLayout.LayoutParams(0, dp(40), 1f))
                fb.addView(Button(this@MainActivity).apply {
                    text = "Ignorar"
                    isAllCaps = false
                    textSize = 11f
                    setTextColor(accent)
                    setBackgroundColor(Color.TRANSPARENT)
                    setOnClickListener {
                        val ids = dismissedIds()
                        ids.add(rec.item.id)
                        prefs.edit().putStringSet("dismissed", ids).apply()
                        renderContent()
                    }
                })
                content.addView(fb)
                content.addView(space(10))
            }
        }
        content.addView(label(if (buscando) "RESULTADOS DA BUSCA · ${results.size} ITENS (TODAS AS CATEGORIAS)" else "CONTEÚDOS SELECIONADOS · ${results.size} ITENS", 9, muted, true))
        content.addView(space(8))
        if (results.isEmpty()) content.addView(body(when {
            buscando && universeFilter != "Todos" -> "Nada neste universo para \"$q\". Toque em Todos ou mude a busca."
            buscando -> "Nada encontrado para \"$q\". Tente um conceito, como \"espectroscopia\" ou \"memória\"."
            universeFilter != "Todos" -> "Nenhum conteúdo neste universo com essa busca. Toque em Todos para ver tudo."
            else -> "Nenhum resultado. Experimente outra busca ou categoria."
        }))
        results.forEach { content.addView(discoveryCard(it)) }
        content.addView(space(8))
        content.addView(body("Seleção inicial de conteúdos reais com fontes externas. O feed ainda não é atualizado automaticamente; as recomendações são locais e explicáveis."))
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
        card.addView(label("FONTE: ${item.sourceLabel}", 9, muted, true))
        if (metaFor(item).date.isBlank()) card.addView(label("DATA NÃO REGISTRADA — VERIFICAR NA FONTE", 9, accent, true))
        val sinalCard = editorialFlags(item).firstOrNull { !(metaFor(item).date.isBlank() && it.startsWith("Data não registrada")) }
        if (sinalCard != null) card.addView(label("SINAL DE ALERTA: $sinalCard", 9, accent, true))
        val actions = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL }
        actions.addView(Button(this).apply {
            text = "Explorar"
            isAllCaps = false
            textSize = 11f
            setTextColor(ink)
            setBackgroundColor(Color.TRANSPARENT)
            setOnClickListener { openDetail(item) }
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

    private fun openDetail(item: Discovery) {
        detailReturnPage = page
        detailId = item.id
        page = Page.DETAIL
        render()
    }

    private fun aiUrl(): String = prefs.getString("ollama_url", "") ?: ""
    private fun aiModel(): String = prefs.getString("ollama_model", "qwen2.5:0.5b")?.takeIf { it.isNotBlank() } ?: "qwen2.5:0.5b"

    private fun normalizeOllamaUrl(raw: String): String {
        var u = raw.trim().trimEnd('/')
        if (u.isEmpty()) return ""
        if (!u.startsWith("http://") && !u.startsWith("https://")) u = "http://$u"
        if (u.endsWith("/api/chat")) u = u.dropLast("/api/chat".length).trimEnd('/')
        return u.trimEnd('/')
    }

    private fun askOllamaPrompt(baseRaw: String, model: String, sistema: String, usuario: String): String {
        val base = normalizeOllamaUrl(baseRaw)
        if (base.isEmpty()) throw IllegalStateException("URL do Ollama não configurada (Perfil → IA local).")
        val payload = JSONObject()
            .put("model", model)
            .put("stream", false)
            .put("options", JSONObject().put("temperature", 0.2).put("num_predict", 300))
            .put("messages", JSONArray()
                .put(JSONObject().put("role", "system").put("content", sistema))
                .put(JSONObject().put("role", "user").put("content", usuario)))
        val conn = (URL("$base/api/chat").openConnection() as HttpURLConnection).apply {
            requestMethod = "POST"
            connectTimeout = 10000
            readTimeout = 180000
            setRequestProperty("Content-Type", "application/json")
            doOutput = true
        }
        conn.outputStream.use { it.write(payload.toString().toByteArray(Charsets.UTF_8)) }
        val code = conn.responseCode
        val corpoBytes = (if (code in 200..299) conn.inputStream else conn.errorStream)?.readBytes()
        val corpo = if (corpoBytes == null) "" else String(corpoBytes, Charsets.UTF_8)
        if (code !in 200..299) throw IllegalStateException("HTTP $code — ${corpo.take(180)}")
        val content = JSONObject(corpo).optJSONObject("message")?.optString("content").orEmpty().trim()
        return content.ifBlank { "A IA respondeu vazio." }
    }

    private fun askOllama(baseRaw: String, model: String, item: Discovery, pergunta: String): String {
        val sistema = "Você é o assistente de leitura do Feedia. Responda em português brasileiro, curto (até 3 frases, salvo se pedirem resumo), SOMENTE com base no conteúdo fornecido. Se a resposta não estiver no conteúdo, responda exatamente: Não encontrei isso no conteúdo. Não invente fatos, fontes ou links."
        val usuario = "Conteúdo:\nTítulo: ${item.title}\nFonte: ${item.sourceLabel}\n\n${item.detail}\n\nPergunta: $pergunta"
        return askOllamaPrompt(baseRaw, model, sistema, usuario)
    }

    private fun parseGeneratedSteps(resp: String, project: Project): List<String> {
        val existentes = project.steps.map { it.text.trim().lowercase() }.toSet()
        val resultado = mutableListOf<String>()
        resp.lineSequence().forEach { raw ->
            if (resultado.size < 8) {
                val limpa = raw.trim().replace(Regex("^\\d+[.)]\\s*"), "").trim().trim('-', '•', '*', ' ').trim()
                if (limpa.length >= 4 && !existentes.contains(limpa.lowercase()) && !resultado.any { it.equals(limpa, true) }) {
                    resultado += limpa
                }
            }
        }
        return resultado
    }

    private fun renderDetail() {
        val item = discoveries.firstOrNull { it.id == detailId }
        if (item == null) {
            detailId = null
            page = detailReturnPage
            renderContent()
            return
        }
        val meta = metaFor(item)
        content.addView(Button(this).apply {
            text = "← Voltar"
            isAllCaps = false
            gravity = Gravity.START
            setTextColor(ink)
            setBackgroundColor(Color.TRANSPARENT)
            setOnClickListener { page = detailReturnPage; render() }
        })
        content.addView(label(item.type, 9, accent, true))
        content.addView(title(item.title, 24))
        content.addView(body(item.description))
        content.addView(space(6))
        content.addView(label("UNIVERSO", 9, accent, true))
        content.addView(body(meta.universe))
        content.addView(label("CONCEITOS", 9, accent, true))
        content.addView(body(meta.concepts.joinToString(", ")))
        content.addView(label("DATA DA FONTE", 9, accent, true))
        content.addView(body(meta.date.ifBlank { "não registrada" }))
        content.addView(label("CONFIANÇA EDITORIAL", 9, accent, true))
        content.addView(body(meta.confidence + " — fonte: " + item.sourceLabel))
        content.addView(label("DIVERGÊNCIAS E LIMITES", 9, accent, true))
        content.addView(body(meta.divergenceNote))
        content.addView(label("ATUALIZAÇÃO", 9, accent, true))
        content.addView(body(meta.freshnessNote))
        content.addView(label("ALERTAS EDITORIAIS", 9, accent, true))
        val sinais = editorialFlags(item)
        content.addView(body(if (sinais.isEmpty()) "Nenhum sinal editorial além das notas acima." else sinais.joinToString("\n") { "• $it" }))
        content.addView(space(8))
        content.addView(Button(this).apply {
            text = "Abrir fonte original"
            isAllCaps = false
            setTextColor(ink)
            background = rounded(Color.WHITE, line, 10)
            setOnClickListener { openSource(item.sourceUrl) }
        })
        content.addView(space(14))
        content.addView(label("CONTEÚDO", 9, accent, true))
        content.addView(body(item.detail))
        val rels = relationsFor(item)
        if (rels.isNotEmpty()) {
            content.addView(space(10))
            content.addView(label("RELAÇÕES", 9, accent, true))
            rels.forEach { (relacionado, rotulo) ->
                content.addView(Button(this).apply {
                    text = "$rotulo: ${relacionado.title}"
                    isAllCaps = false
                    gravity = Gravity.START
                    setTextColor(accent)
                    setBackgroundColor(Color.TRANSPARENT)
                    setOnClickListener {
                        detailId = relacionado.id
                        renderContent()
                        content.post { (content.parent as? ScrollView)?.smoothScrollTo(0, 0) }
                    }
                })
            }
        }
        content.addView(space(16))
        content.addView(label("PERGUNTAR À IA LOCAL", 9, accent, true))
        content.addView(body("Responde só com base neste conteúdo, usando o modelo do Ollama configurado no Perfil."))
        val perguntaInput = EditText(this).apply {
            hint = "Ex.: O que foi encontrado na atmosfera de K2-18 b?"
            gravity = Gravity.TOP
            minLines = 2
        }
        content.addView(perguntaInput, LinearLayout.LayoutParams(-1, -2))
        content.addView(space(8))
        val resposta = body("")
        val askButton = Button(this).apply {
            text = "Perguntar à IA"
            isAllCaps = false
            setTextColor(Color.WHITE)
            background = rounded(ink, ink, 10)
        }
        askButton.setOnClickListener {
            val pergunta = perguntaInput.text.toString().trim()
            if (pergunta.isEmpty()) {
                Toast.makeText(this@MainActivity, "Digite uma pergunta primeiro.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val url = aiUrl()
            if (url.isBlank()) {
                resposta.text = "Configure o endereço do Ollama no PC em Perfil → IA Local (ex.: http://192.168.0.127:11434) e salve."
                return@setOnClickListener
            }
            askButton.isEnabled = false
            resposta.text = "Consultando a IA local..."
            Thread {
                try {
                    val resp = askOllama(url, aiModel(), item, pergunta)
                    runOnUiThread {
                        resposta.text = resp
                        askButton.isEnabled = true
                    }
                } catch (e: Exception) {
                    runOnUiThread {
                        resposta.text = "Não consegui falar com o Ollama do PC: ${e.message}\nConfira se ele está rodando acessível pela rede (OLLAMA_HOST=0.0.0.0:11434 no PC e porta 11434 liberada no firewall)."
                        askButton.isEnabled = true
                    }
                }
            }.start()
        }
        content.addView(askButton)
        content.addView(space(8))
        content.addView(resposta)
    }

    private fun openSource(url: String) {
        runCatching {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        }.onFailure {
            AlertDialog.Builder(this)
                .setMessage("Não foi possível abrir a fonte neste momento.")
                .setPositiveButton("OK", null)
                .show()
        }
    }

    private fun renderLibrary() {
        content.addView(label("SEU CONHECIMENTO, ORGANIZADO", 9, accent, true))
        content.addView(title("Minha biblioteca", 27))
        content.addView(body("Descobertas que você escolheu guardar."))
        content.addView(space(14))
        content.addView(label("MAPA DO CONHECIMENTO", 9, accent, true))
        val savedForMap = discoveries.filter { savedIds().contains(it.id) }
        knowledgeMeta.values.map { it.universe }.distinct().sorted().forEach { universe ->
            val inFeed = discoveries.filter { metaFor(it).universe == universe }
            val inSaved = savedForMap.filter { metaFor(it).universe == universe }
            content.addView(body("$universe — ${inSaved.size} na sua biblioteca · ${inFeed.size} no feed"))
            val conceitos = inSaved.flatMap { metaFor(it).concepts }.distinct()
            if (conceitos.isNotEmpty()) content.addView(body("Conceitos salvos: " + conceitos.joinToString(", ")))
        }
        content.addView(body("Confiança editorial: Alta = fonte primária/oficial; Média = conteúdo derivado (desafio/exercício)."))
        content.addView(space(14))
        val saved = discoveries.filter { savedIds().contains(it.id) }
        if (saved.isEmpty()) content.addView(body("Sua biblioteca está vazia. Explore e salve algo para começar."))
        saved.forEach { content.addView(discoveryCard(it)) }
    }

    private inner class KnowledgeMapView(context: android.content.Context) : View(context) {
        var onNodeTap: ((Discovery) -> Unit)? = null
        private val centers = mutableMapOf<String, Pair<Float, Float>>()
        private val nodePaint = Paint(Paint.ANTI_ALIAS_FLAG)
        private val linePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            strokeWidth = 2f * resources.displayMetrics.density
            color = accent
        }
        private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            textSize = 10f * resources.displayMetrics.density
            color = ink
            textAlign = Paint.Align.CENTER
        }

        private fun computeCenters(w: Float, h: Float) {
            centers.clear()
            val universes = discoveries.map { metaFor(it).universe }.distinct().sorted()
            universes.forEachIndexed { ui, universe ->
                val itens = discoveries.filter { metaFor(it).universe == universe }
                val cx = w * if (ui == 0) 0.28f else 0.72f
                val cy = h * if (ui == 0) 0.36f else 0.68f
                val radius = min(w * 0.17f, h * 0.24f)
                itens.forEachIndexed { idx, item ->
                    if (itens.size == 1) {
                        centers[item.id] = cx to cy
                    } else {
                        val ang = (-90.0 + idx * 360.0 / itens.size) * Math.PI / 180.0
                        centers[item.id] = (cx + radius * cos(ang).toFloat()) to (cy + radius * sin(ang).toFloat())
                    }
                }
            }
        }

        override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
            super.onSizeChanged(w, h, oldw, oldh)
            if (w > 0 && h > 0) computeCenters(w.toFloat(), h.toFloat())
        }

        override fun onDraw(canvas: Canvas) {
            super.onDraw(canvas)
            if (centers.isEmpty() && width > 0) computeCenters(width.toFloat(), height.toFloat())
            val density = resources.displayMetrics.density
            knowledgeRelations.forEach { rel ->
                val a = centers[rel.fromId]
                val b = centers[rel.toId]
                if (a != null && b != null) canvas.drawLine(a.first, a.second, b.first, b.second, linePaint)
            }
            val salvo = savedIds()
            discoveries.forEach { item ->
                val c = centers[item.id] ?: return@forEach
                val r = 20f * density
                nodePaint.style = Paint.Style.FILL
                nodePaint.color = if (salvo.contains(item.id)) accent else Color.WHITE
                canvas.drawCircle(c.first, c.second, r, nodePaint)
                nodePaint.style = Paint.Style.STROKE
                nodePaint.color = ink
                nodePaint.strokeWidth = 2f * density
                canvas.drawCircle(c.first, c.second, r, nodePaint)
                canvas.drawText(item.id, c.first, c.second + r + 12f * density, textPaint)
            }
        }

        override fun onTouchEvent(event: MotionEvent): Boolean {
            if (event.action == MotionEvent.ACTION_UP) {
                var best: Discovery? = null
                var bestDist = Float.MAX_VALUE
                discoveries.forEach { item ->
                    val c = centers[item.id] ?: return@forEach
                    val dx = event.x - c.first
                    val dy = event.y - c.second
                    val dist = sqrt(dx * dx + dy * dy)
                    if (dist < bestDist) { bestDist = dist; best = item }
                }
                val escolhido = best
                if (escolhido != null && bestDist <= 34f * resources.displayMetrics.density) {
                    performClick()
                    onNodeTap?.invoke(escolhido)
                    return true
                }
            }
            return super.onTouchEvent(event)
        }

        override fun performClick(): Boolean {
            super.performClick()
            return true
        }
    }

    private fun renderMap() {
        content.addView(label("MAPA VISUAL", 9, accent, true))
        content.addView(title("Mapa do conhecimento", 27))
        content.addView(body("Cada círculo é um conteúdo, agrupado por universo. As linhas são as relações registradas entre eles. Toque em um nó para abrir. Círculo preenchido = salvo na sua biblioteca."))
        content.addView(space(12))
        val mapView = KnowledgeMapView(this).apply {
            background = rounded(Color.WHITE, line, 14)
            onNodeTap = { item -> openDetail(item) }
        }
        content.addView(mapView, LinearLayout.LayoutParams(-1, dp(300)))
        content.addView(space(8))
        content.addView(body("Legenda: linhas = relações tipadas (detalhe de cada item mostra o tipo)."))
        content.addView(space(12))
        discoveries.map { metaFor(it).universe }.distinct().sorted().forEach { universe ->
            content.addView(label(universe.uppercase(), 9, accent, true))
            discoveries.filter { metaFor(it).universe == universe }.forEach { item ->
                val salvo = savedIds().contains(item.id)
                content.addView(Button(this).apply {
                    text = (if (salvo) "● " else "○ ") + item.title
                    isAllCaps = false
                    gravity = Gravity.START
                    setTextColor(ink)
                    setBackgroundColor(Color.TRANSPARENT)
                    setOnClickListener { openDetail(item) }
                })
            }
            content.addView(space(8))
        }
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
        val fmtProjeto = SimpleDateFormat("dd/MM/yyyy", Locale("pt", "BR"))
        if (all.isEmpty()) content.addView(body("Nenhum projeto iniciado. Uma ideia pequena já é um bom começo."))
        all.forEach { project ->
            val card = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(dp(14), dp(12), dp(14), dp(10))
                background = rounded(Color.WHITE, line, 12)
            }
            card.addView(title(project.name, 18))
            val feitas = project.steps.count { it.done }
            card.addView(label("$feitas de ${project.steps.size} etapas concluídas", 9, muted, true))
            if (project.createdAt > 0) card.addView(label("CRIADO EM " + fmtProjeto.format(Date(project.createdAt)), 9, muted, true))
            if (project.steps.isEmpty()) {
                card.addView(body("Nenhuma etapa ainda. Adicione a primeira."))
            } else {
                project.steps.forEach { step ->
                    val cb = CheckBox(this@MainActivity).apply {
                        text = step.text
                        isChecked = step.done
                        setTextColor(ink)
                        textSize = 14f
                    }
                    cb.setOnCheckedChangeListener { _, checked ->
                        val atual = projects()
                        val alvo = atual.firstOrNull { it.id == project.id }
                        val passo = alvo?.steps?.firstOrNull { it.id == step.id }
                        if (alvo != null && passo != null) {
                            val idx = alvo.steps.indexOf(passo)
                            alvo.steps[idx] = passo.copy(done = checked)
                            alvo.history.add(ProjectHistory(UUID.randomUUID().toString(), (if (checked) "Etapa concluída: " else "Etapa reaberta: ") + passo.text, System.currentTimeMillis()))
                            saveProjects(atual)
                            renderContent()
                        }
                    }
                    card.addView(cb)
                }
            }
            val aiStatus = body("")
            val actions = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
            actions.addView(Button(this@MainActivity).apply {
                text = "＋ Etapa"
                isAllCaps = false
                textSize = 11f
                setTextColor(ink)
                setBackgroundColor(Color.TRANSPARENT)
                setOnClickListener {
                    val input = EditText(this@MainActivity).apply { hint = "Ex.: Pesquisar fontes e montar o roteiro" }
                    AlertDialog.Builder(this@MainActivity)
                        .setTitle("Nova etapa — " + project.name)
                        .setView(input)
                        .setNegativeButton("Cancelar", null)
                        .setPositiveButton("Adicionar") { _, _ ->
                            val texto = input.text.toString().trim()
                            if (texto.isNotEmpty()) {
                                val atual = projects()
                                atual.firstOrNull { it.id == project.id }?.let { alvo ->
                                    alvo.steps.add(ProjectStep(UUID.randomUUID().toString(), texto, false))
                                    alvo.history.add(ProjectHistory(UUID.randomUUID().toString(), "Etapa adicionada: $texto", System.currentTimeMillis()))
                                }
                                saveProjects(atual)
                                renderContent()
                            }
                        }.show()
                }
            }, LinearLayout.LayoutParams(0, dp(40), 1f))
            actions.addView(Button(this@MainActivity).apply {
                text = "Anexar arquivo"
                isAllCaps = false
                textSize = 11f
                setTextColor(ink)
                setBackgroundColor(Color.TRANSPARENT)
                setOnClickListener {
                    pendingFileProjectId = project.id
                    val pick = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                        addCategory(Intent.CATEGORY_OPENABLE)
                        type = "*/*"
                        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION)
                    }
                    startActivityForResult(pick, 4107)
                }
            }, LinearLayout.LayoutParams(0, dp(40), 1f))
            val gerarBtn = Button(this@MainActivity).apply {
                text = "Gerar etapas (IA)"
                isAllCaps = false
                textSize = 11f
                setTextColor(ink)
                setBackgroundColor(Color.TRANSPARENT)
            }
            gerarBtn.setOnClickListener {
                val url = aiUrl()
                if (url.isBlank()) {
                    aiStatus.text = "Configure o endereço do Ollama no Perfil → IA Local e salve."
                    return@setOnClickListener
                }
                gerarBtn.isEnabled = false
                aiStatus.text = "Gerando etapas com a IA local..."
                val existentes = project.steps.joinToString(", ") { it.text }
                val usuario = "Projeto: ${project.name}" +
                    (if (existentes.isNotBlank()) "\nEtapas já existentes (não repetir): $existentes" else "\nEtapas já existentes: nenhuma") +
                    "\nGere até 8 etapas práticas e acionáveis para executar este projeto/ideia."
                Thread {
                    try {
                        val resp = askOllamaPrompt(
                            url, aiModel(),
                            "Você é um planejador de projetos do Feedia. Responda SOMENTE com uma lista numerada (1., 2., ...) de até 8 etapas curtas e acionáveis em português brasileiro para executar o projeto/ideia informado. Sem introdução, sem conclusão, sem explicações; uma etapa por linha.",
                            usuario
                        )
                        val novas = parseGeneratedSteps(resp, project)
                        runOnUiThread {
                            gerarBtn.isEnabled = true
                            if (novas.isEmpty()) {
                                aiStatus.text = "A IA não retornou etapas utilizáveis. Tente de novo ou adicione manualmente com + Etapa."
                            } else {
                                aiStatus.text = ""
                                AlertDialog.Builder(this@MainActivity)
                                    .setTitle("Etapas geradas — ${project.name}")
                                    .setMessage(novas.mapIndexed { i, t -> "${i + 1}. $t" }.joinToString("\n"))
                                    .setNegativeButton("Cancelar", null)
                                    .setPositiveButton("Adicionar todas") { _, _ ->
                                        val atual = projects()
                                        atual.firstOrNull { it.id == project.id }?.let { alvo ->
                                            novas.forEach { texto -> alvo.steps.add(ProjectStep(UUID.randomUUID().toString(), texto, false)) }
                                            alvo.history.add(ProjectHistory(UUID.randomUUID().toString(), "Etapas geradas pela IA: ${novas.size} adicionadas", System.currentTimeMillis()))
                                        }
                                        saveProjects(atual)
                                        renderContent()
                                    }.show()
                            }
                        }
                    } catch (e: Exception) {
                        runOnUiThread {
                            gerarBtn.isEnabled = true
                            aiStatus.text = "Não consegui falar com o Ollama do PC: ${e.message}"
                        }
                    }
                }.start()
            }
            actions.addView(gerarBtn)
            actions.addView(Button(this@MainActivity).apply {
                text = "Excluir projeto"
                isAllCaps = false
                textSize = 11f
                setTextColor(accent)
                setBackgroundColor(Color.TRANSPARENT)
                setOnClickListener {
                    AlertDialog.Builder(this@MainActivity)
                        .setTitle("Excluir projeto?")
                        .setMessage("“${project.name}” e suas etapas serão removidos deste aparelho.")
                        .setNegativeButton("Cancelar", null)
                        .setPositiveButton("Excluir") { _, _ ->
                            saveProjects(projects().filterNot { it.id == project.id })
                            renderContent()
                        }
                        .show()
                }
            })
            card.addView(actions)
            card.addView(aiStatus)
            if (project.files.isNotEmpty()) {
                card.addView(label("ARQUIVOS · ${project.files.size}", 9, accent, true))
                project.files.forEach { file ->
                    val nomeExibicao = if (file.version > 1) "${file.name} · v${file.version}" else file.name
                    val row = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL }
                    row.addView(body(nomeExibicao), LinearLayout.LayoutParams(0, -2, 1f))
                    row.addView(Button(this@MainActivity).apply {
                        text = "Abrir"
                        isAllCaps = false
                        textSize = 11f
                        setTextColor(ink)
                        setBackgroundColor(Color.TRANSPARENT)
                        setOnClickListener {
                            val view = Intent(Intent.ACTION_VIEW).apply {
                                setDataAndType(Uri.parse(file.uri), "*/*")
                                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                            }
                            runCatching { startActivity(view) }.onFailure {
                                Toast.makeText(this@MainActivity, "Nenhum app abriu este arquivo.", Toast.LENGTH_SHORT).show()
                            }
                        }
                    })
                    row.addView(Button(this@MainActivity).apply {
                        text = "Remover"
                        isAllCaps = false
                        textSize = 11f
                        setTextColor(accent)
                        setBackgroundColor(Color.TRANSPARENT)
                        setOnClickListener {
                            AlertDialog.Builder(this@MainActivity)
                                .setTitle("Remover arquivo?")
                                .setMessage("“$nomeExibicao” sairá do projeto (o arquivo original no Android não é apagado).")
                                .setNegativeButton("Cancelar", null)
                                .setPositiveButton("Remover") { _, _ ->
                                    val atual = projects()
                                    atual.firstOrNull { it.id == project.id }?.let { alvo ->
                                        alvo.files.removeAll { it.id == file.id }
                                        alvo.history.add(ProjectHistory(UUID.randomUUID().toString(), "Arquivo removido: $nomeExibicao", System.currentTimeMillis()))
                                    }
                                    saveProjects(atual)
                                    renderContent()
                                }
                                .show()
                        }
                    })
                    card.addView(row)
                }
            }
            card.addView(label("HISTÓRICO", 9, accent, true))
            if (project.history.isEmpty()) {
                card.addView(body("Sem registros ainda."))
            } else {
                project.history.takeLast(3).reversed().forEach { h ->
                    card.addView(label(fmtProjeto.format(Date(h.createdAt)) + " · " + h.text, 9, muted, false))
                }
            }
            content.addView(card, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(9) })
        }
        content.addView(space(18))
        content.addView(label("LABORATÓRIO", 9, accent, true))
        content.addView(title("Experimentos práticos", 22))
        content.addView(body("Use as Possibilidades do Explorar como experimentos: registre tentativas, dificuldades e resultados."))
        content.addView(space(10))
        discoveries.filter { it.category == "Possibilidades" }.forEach { item ->
            val card = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(dp(14), dp(12), dp(14), dp(10))
                background = rounded(Color.WHITE, line, 12)
            }
            card.addView(label(item.type, 9, accent, true))
            card.addView(body(item.title))
            val actions = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
            actions.addView(Button(this@MainActivity).apply {
                text = "Iniciar experimento"
                isAllCaps = false
                textSize = 11f
                setTextColor(ink)
                setBackgroundColor(Color.TRANSPARENT)
                setOnClickListener { registerLabAttempt(item) }
            }, LinearLayout.LayoutParams(0, dp(40), 1f))
            actions.addView(Button(this@MainActivity).apply {
                text = "Detalhes"
                isAllCaps = false
                textSize = 11f
                setTextColor(accent)
                setBackgroundColor(Color.TRANSPARENT)
                setOnClickListener { openDetail(item) }
            })
            card.addView(actions)
            content.addView(card, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(9) })
        }
        content.addView(space(10))
        val attempts = labAttempts()
        if (attempts.isEmpty()) {
            content.addView(body("Nenhuma tentativa registrada ainda. Comece um experimento acima."))
        } else {
            content.addView(label("SUAS TENTATIVAS · ${attempts.size}", 9, muted, true))
            val fmt = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale("pt", "BR"))
            attempts.forEach { att ->
                val card = LinearLayout(this).apply {
                    orientation = LinearLayout.VERTICAL
                    setPadding(dp(14), dp(12), dp(14), dp(10))
                    background = rounded(Color.WHITE, line, 12)
                }
                card.addView(label(att.discoveryTitle.uppercase(), 9, accent, true))
                card.addView(body(att.text))
                card.addView(label(fmt.format(Date(att.createdAt)), 9, muted, true))
                val feedback = body("")
                val consultar: (String, String, Button) -> Unit = { sistema, rotulo, botao ->
                    val url = aiUrl()
                    if (url.isBlank()) {
                        feedback.text = "Configure o endereço do Ollama no Perfil → IA Local e salve."
                    } else {
                        botao.isEnabled = false
                        feedback.text = "Consultando IA local ($rotulo)..."
                        val descoberta = discoveries.firstOrNull { it.id == att.discoveryId }
                        val contexto = descoberta?.let { "Conteúdo de referência:\nTítulo: ${it.title}\nFonte: ${it.sourceLabel}\n\n${it.detail}\n\n" } ?: ""
                        val usuario = contexto + "Tentativa registrada pelo usuário:\n${att.text}"
                        Thread {
                            try {
                                val resp = askOllamaPrompt(url, aiModel(), sistema, usuario)
                                runOnUiThread {
                                    feedback.text = rotulo + ": " + resp
                                    botao.isEnabled = true
                                }
                            } catch (e: Exception) {
                                runOnUiThread {
                                    feedback.text = "Não consegui falar com o Ollama do PC: ${e.message}"
                                    botao.isEnabled = true
                                }
                            }
                        }.start()
                    }
                }
                card.addView(Button(this@MainActivity).apply {
                    text = "Registrar como habilidade no perfil"
                    isAllCaps = false
                    textSize = 11f
                    setTextColor(ink)
                    setBackgroundColor(Color.TRANSPARENT)
                    setOnClickListener {
                        val entries = profileEntries()
                        val textoPerfil = "Experimento: ${att.discoveryTitle} — ${att.text.take(120)}"
                        val jaExiste = entries.any { it.type == "Habilidade" && it.evidence == "Demonstrado na prática" && it.text == textoPerfil }
                        if (jaExiste) {
                            Toast.makeText(this@MainActivity, "Já está no seu perfil.", Toast.LENGTH_SHORT).show()
                        } else {
                            entries.add(0, ProfileEntry(UUID.randomUUID().toString(), "Habilidade", "Demonstrado na prática", textoPerfil, att.createdAt))
                            saveProfileEntries(entries)
                            Toast.makeText(this@MainActivity, "Registrado no perfil como habilidade demonstrada.", Toast.LENGTH_SHORT).show()
                        }
                    }
                })
                val actions = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
                actions.addView(Button(this@MainActivity).apply {
                    text = "Instrutora"
                    isAllCaps = false
                    textSize = 11f
                    setTextColor(ink)
                    setBackgroundColor(Color.TRANSPARENT)
                    setOnClickListener {
                        consultar("Você é a instrutora do Laboratório do Feedia. Com base SOMENTE no conteúdo de referência e na tentativa fornecidos, explique em português, curto (até 4 frases), o conceito principal, aponte onde a tentativa está certa e proponha UM próximo passo prático pequeno. Se a tentativa não tiver relação com o conteúdo, diga isso. Não invente resultados que não estejam na tentativa.", "Instrutora", it as Button)
                    }
                }, LinearLayout.LayoutParams(0, dp(40), 1f))
                actions.addView(Button(this@MainActivity).apply {
                    text = "Avaliar"
                    isAllCaps = false
                    textSize = 11f
                    setTextColor(accent)
                    setBackgroundColor(Color.TRANSPARENT)
                    setOnClickListener {
                        consultar("Você é a avaliadora do Laboratório do Feedia. Avalie SOMENTE a tentativa fornecida, usando o conteúdo de referência como critério. Responda em português, curto: 1) o que está correto, 2) lacuna principal, 3) um ajuste concreto para a próxima tentativa. Não invente nada que não esteja na tentativa nem no conteúdo.", "Avaliar", it as Button)
                    }
                }, LinearLayout.LayoutParams(0, dp(40), 1f))
                actions.addView(Button(this@MainActivity).apply {
                    text = "Excluir tentativa"
                    isAllCaps = false
                    textSize = 11f
                    setTextColor(accent)
                    setBackgroundColor(Color.TRANSPARENT)
                    setOnClickListener {
                        AlertDialog.Builder(this@MainActivity)
                            .setTitle("Excluir tentativa?")
                            .setMessage("Essa tentativa será removida do laboratório deste aparelho.")
                            .setNegativeButton("Cancelar", null)
                            .setPositiveButton("Excluir") { _, _ ->
                                saveLabAttempts(labAttempts().filterNot { it.id == att.id })
                                renderContent()
                            }
                            .show()
                    }
                })
                card.addView(actions)
                val actions2 = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
                actions2.addView(Button(this@MainActivity).apply {
                    text = "Parceira"
                    isAllCaps = false
                    textSize = 11f
                    setTextColor(ink)
                    setBackgroundColor(Color.TRANSPARENT)
                    setOnClickListener { openPartnerDialog(att) }
                }, LinearLayout.LayoutParams(0, dp(40), 1f))
                actions2.addView(Button(this@MainActivity).apply {
                    text = "Orientar"
                    isAllCaps = false
                    textSize = 11f
                    setTextColor(accent)
                    setBackgroundColor(Color.TRANSPARENT)
                    setOnClickListener {
                        consultar("Você é a orientadora do Laboratório do Feedia. Com base SOMENTE no conteúdo de referência e na tentativa fornecidos, responda em português, curto: 1) onde o usuário está agora, 2) próximo passo recomendado e por quê, 3) risco ou lacuna a vigiar. Não invente resultados fora da tentativa e do conteúdo.", "Orientadora", it as Button)
                    }
                }, LinearLayout.LayoutParams(0, dp(40), 1f))
                card.addView(actions2)
                card.addView(feedback)
                content.addView(card, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(9) })
            }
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
                    val agora = System.currentTimeMillis()
                    all.add(Project(UUID.randomUUID().toString(), name, agora, mutableListOf(), mutableListOf(), mutableListOf(ProjectHistory(UUID.randomUUID().toString(), "Projeto criado", agora))))
                    saveProjects(all)
                    renderContent()
                }
            }.show()
    }

    private data class TimelineEvent(val atMillis: Long, val label: String, val detail: String)

    private fun timelineEvents(): List<TimelineEvent> {
        val out = mutableListOf<TimelineEvent>()
        profileEntries().forEach { e ->
            out += TimelineEvent(e.createdAt, "Perfil · ${e.type}", e.text)
        }
        labAttempts().forEach { a ->
            out += TimelineEvent(a.createdAt, "Laboratório · tentativa", a.discoveryTitle + " — " + a.text)
        }
        projects().forEach { p ->
            if (p.createdAt > 0) out += TimelineEvent(p.createdAt, "Projeto · criado", p.name)
            p.history.forEach { h ->
                out += TimelineEvent(h.createdAt, "Projeto · ${p.name}", h.text)
            }
        }
        return out.sortedByDescending { it.atMillis }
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
        content.addView(space(14))
        content.addView(label("RESUMO DA SUA ATIVIDADE", 9, accent, true))
        content.addView(body("Utilidade medida por aplicação — salvar, marcar como útil, tentar e concluir etapas — não por tempo de tela."))
        val tentativasResumo = labAttempts()
        val projetosResumo = projects()
        val etapasTotal = projetosResumo.sumOf { it.steps.size }
        val etapasFeitas = projetosResumo.sumOf { p -> p.steps.count { it.done } }
        val projetosComProgresso = projetosResumo.count { p -> p.steps.any { it.done } }
        content.addView(body("Conteúdos salvos na biblioteca: ${savedIds().size}"))
        content.addView(body("Recomendações marcadas como úteis: ${usefulIds().size}"))
        content.addView(body("Tentativas no laboratório: ${tentativasResumo.size} em ${tentativasResumo.map { it.discoveryId }.distinct().size} experimento(s)"))
        content.addView(body("Projetos: ${projetosResumo.size} · com progresso: $projetosComProgresso · etapas concluídas: $etapasFeitas de $etapasTotal"))
        content.addView(body("Perfil: ${entries.size} informação(ões) — ${entries.count { it.evidence == "Informado por mim" }} declaradas, ${entries.count { it.evidence == "Demonstrado na prática" }} demonstradas, ${entries.count { it.evidence == "Hipótese da IA" }} hipóteses"))
        content.addView(space(14))
        content.addView(label("LINHA DO TEMPO DA SUA EVOLUÇÃO", 9, accent, true))
        content.addView(body("Tentativas, registros do perfil e eventos dos projetos, do mais recente para o mais antigo."))
        val eventos = timelineEvents()
        if (eventos.isEmpty()) {
            content.addView(body("Nenhuma atividade registrada ainda."))
        } else {
            val fmtTimeline = SimpleDateFormat("dd/MM/yyyy", Locale("pt", "BR"))
            eventos.take(15).forEach { ev ->
                val quando = if (ev.atMillis > 0) fmtTimeline.format(Date(ev.atMillis)) else "sem data"
                content.addView(body("$quando — ${ev.label}: ${ev.detail.take(160)}"))
            }
        }
        content.addView(space(14))
        content.addView(label("IA LOCAL (OLLAMA NO PC)", 9, accent, true))
        content.addView(body("Endereço do Ollama rodando no seu PC na mesma Wi-Fi (ex.: http://192.168.0.127:11434). No PC, rode o Ollama com OLLAMA_HOST=0.0.0.0:11434 e libere a porta 11434 no firewall — sem isso, a pergunta sobre o conteúdo não conecta."))
        val aiUrlInput = EditText(this).apply {
            hint = "http://192.168.0.127:11434"
            setText(prefs.getString("ollama_url", ""))
            setSingleLine(true)
        }
        content.addView(aiUrlInput, LinearLayout.LayoutParams(-1, -2))
        content.addView(space(8))
        val aiModels = listOf("qwen2.5:0.5b", "qwen-fast", "qwen-long", "qwen2.5-coder:1.5b")
        val aiModelSpinner = Spinner(this).apply {
            adapter = ArrayAdapter(this@MainActivity, android.R.layout.simple_spinner_dropdown_item, aiModels)
            val salvo = prefs.getString("ollama_model", "qwen2.5:0.5b") ?: "qwen2.5:0.5b"
            val idx = aiModels.indexOf(salvo)
            setSelection(if (idx >= 0) idx else 0)
        }
        content.addView(aiModelSpinner, LinearLayout.LayoutParams(-1, -2))
        content.addView(space(8))
        content.addView(Button(this).apply {
            text = "Salvar IA local"
            isAllCaps = false
            setTextColor(ink)
            background = rounded(Color.WHITE, line, 10)
            setOnClickListener {
                prefs.edit()
                    .putString("ollama_url", normalizeOllamaUrl(aiUrlInput.text.toString()))
                    .putString("ollama_model", aiModels[aiModelSpinner.selectedItemPosition])
                    .apply()
                Toast.makeText(this@MainActivity, "IA local salva.", Toast.LENGTH_SHORT).show()
            }
        })
        content.addView(space(10))
        content.addView(Button(this).apply {
            text = "Exportar meus dados (JSON)"
            isAllCaps = false
            setTextColor(ink)
            background = rounded(Color.WHITE, line, 10)
            setOnClickListener {
                val export = JSONObject()
                val arr = JSONArray()
                profileEntries().forEach { entry ->
                    arr.put(JSONObject().put("id", entry.id).put("type", entry.type)
                        .put("evidence", entry.evidence).put("text", entry.text).put("createdAt", entry.createdAt))
                }
                export.put("app", "Feedia")
                    .put("exportadoEmMillis", System.currentTimeMillis())
                    .put("perfil", arr)
                    .put("biblioteca", JSONArray(savedIds().sorted()))
                    .put("projetos", projectsJson(projects()))
                    .put("tentativas", labAttemptsJson(labAttempts()))
                    .put("uteis", JSONArray(usefulIds().sorted()))
                    .put("ignoradas", JSONArray(dismissedIds().sorted()))
                val send = Intent(Intent.ACTION_SEND).apply {
                    type = "application/json"
                    putExtra(Intent.EXTRA_SUBJECT, "Feedia - meus dados")
                    putExtra(Intent.EXTRA_TEXT, export.toString(2))
                }
                startActivity(Intent.createChooser(send, "Exportar meus dados"))
            }
        })
        content.addView(space(8))
        content.addView(Button(this).apply {
            text = "Importar backup (JSON)"
            isAllCaps = false
            setTextColor(ink)
            background = rounded(Color.WHITE, line, 10)
            setOnClickListener {
                val pick = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                    addCategory(Intent.CATEGORY_OPENABLE)
                    type = "application/json"
                }
                startActivityForResult(pick, 4108)
            }
        })
        content.addView(space(8))
        content.addView(Button(this).apply {
            text = "Apagar todos os meus dados"
            isAllCaps = false
            setTextColor(accent)
            background = rounded(Color.WHITE, line, 10)
            setOnClickListener {
                AlertDialog.Builder(this@MainActivity)
                    .setTitle("Apagar todos os dados?")
                    .setMessage("Isso apaga perfil, biblioteca salva e projetos deste aparelho. Não dá para desfazer. Exporte antes se quiser guardar uma cópia.")
                    .setNegativeButton("Cancelar", null)
                    .setPositiveButton("Apagar todos") { _, _ ->
                        prefs.edit().clear().apply()
                        renderContent()
                    }
                    .show()
            }
        })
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
