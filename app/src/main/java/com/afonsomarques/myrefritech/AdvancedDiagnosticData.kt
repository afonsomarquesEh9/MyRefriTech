package com.afonsomarques.myrefritech

data class AdvancedCause(
    val title: String,
    val checks: List<DiagnosticCheck>
)

data class AdvancedSymptom(
    val title: String,
    val question: String,
    val causes: List<AdvancedCause>
)

data class AdvancedModule(
    val id: String,
    val title: String,
    val symptoms: List<AdvancedSymptom>,
    val completeScan: List<DiagnosticCheck>
)

private fun cause(title: String, vararg checks: Pair<String, String>) = AdvancedCause(
    title = title,
    checks = checks.map { (checkTitle, description) ->
        DiagnosticCheck(
            title = checkTitle,
            description = description,
            recommendedActions = listOf(
                "Registrar as medições e condições de operação antes de ajustar componentes.",
                "Confirmar a condição com o manual do fabricante e os parâmetros do sistema.",
                "Quando houver circuito elétrico energizado ou fluido refrigerante, atuar somente com profissional qualificado e instrumentos adequados."
            )
        )
    }
)

private fun scanStep(title: String, description: String) = DiagnosticCheck(
    title = title,
    description = description,
    recommendedActions = listOf(
        "Registrar condições, medições e alarmes encontrados.",
        "Confirmar o resultado antes de realizar ajustes ou substituições."
    )
)

val rackDiagnosticModule = AdvancedModule(
    id = "rack",
    title = "Sistema Rack",
    symptoms = listOf(
        AdvancedSymptom("Rack não liga, não parte ou permanece bloqueado", "O controlador indica demanda de refrigeração?", listOf(
            cause("Alimentação elétrica ou cadeia de segurança aberta",
                "Alimentação e disjuntores" to "Verifique alimentação, fusíveis, disjuntores, sequência de fases e tensão dentro da especificação.",
                "Proteções e intertravamentos" to "Verifique pressostatos, proteção térmica, relés de fase, emergência e contatos de segurança."),
            cause("Falha de comando ou controlador",
                "Controlador e saídas" to "Confirme energização, alarmes, modo de operação e comando de partida nas saídas.",
                "Comunicação e permissivos" to "Verifique comunicação entre controlador, módulos, inversores e permissivos externos."),
            cause("Falha elétrica ou mecânica de compressor",
                "Partida do compressor" to "Verifique contatores, relés, inversores, corrente de partida e tensão nos terminais.",
                "Condição mecânica" to "Investigue ruído, travamento, aquecimento anormal e atuação de proteção térmica.")
        )),
        AdvancedSymptom("Refrigeração inexistente ou insuficiente", "Há compressores em operação e diferença de pressão compatível com carga?", listOf(
            cause("Capacidade de compressão insuficiente",
                "Sequência e capacidade" to "Verifique quantidade de compressores ativos, alternância, estágios, inversores e unloaders.",
                "Corrente e desempenho" to "Compare corrente, temperatura de descarga e capacidade de cada compressor com a condição de operação."),
            cause("Alimentação de líquido ou carga de refrigerante inadequada",
                "Carga e vazamentos" to "Investigue vazamentos e carga por medições completas; não conclua apenas por uma leitura de pressão.",
                "Linha de líquido" to "Verifique visor, filtro secador, válvulas solenoides, sub-resfriamento e alimentação do receiver."),
            cause("Troca térmica inadequada",
                "Condensação" to "Verifique limpeza, ventiladores, temperatura ambiente e controle de condensação.",
                "Evaporação" to "Verifique demanda dos evaporadores, ventilação, gelo e distribuição de refrigerante.")
        )),
        AdvancedSymptom("Pressão de sucção alta, baixa ou instável", "A alteração coincide com entrada ou saída de capacidade?", listOf(
            cause("Controle de capacidade ou sensores de sucção",
                "Leitura de pressão" to "Compare transdutor, manômetro de referência e setpoint de sucção.",
                "Escalonamento" to "Verifique tempos mínimos, alternância, estágios, inversores e resposta dos unloaders."),
            cause("Carga térmica ou evaporação anormal",
                "Carga dos evaporadores" to "Avalie portas, produto, ventiladores, gelo e temperatura de retorno.",
                "Válvulas de expansão" to "Verifique superaquecimento, bulbos, equalização e distribuição de refrigerante."),
            cause("Restrição ou retorno de líquido",
                "Restrição no circuito" to "Verifique filtro secador, válvulas, linhas e diferença de temperatura em componentes.",
                "Retorno de líquido" to "Verifique superaquecimento, acumulador e condições que possam levar líquido aos compressores.")
        )),
        AdvancedSymptom("Pressão de descarga ou condensação anormal", "Os ventiladores e o controle de condensação respondem à pressão?", listOf(
            cause("Condensador sujo, obstruído ou com ventilação deficiente",
                "Trocador e fluxo de ar" to "Inspecione limpeza, obstruções, sentido de rotação e vazão dos ventiladores.",
                "Temperatura ambiente" to "Avalie recirculação de ar quente, temperatura externa e instalação do condensador."),
            cause("Controle de condensação ou ventiladores com falha",
                "Comando dos ventiladores" to "Verifique pressostatos, transdutores, inversores, relés e saídas do controlador.",
                "Estágios de ventilação" to "Confirme sequência de entrada e saída dos ventiladores conforme a pressão."),
            cause("Carga ou não condensáveis",
                "Condição de carga" to "Confirme carga, sub-resfriamento e procedimentos de vácuo com medições completas.",
                "Análise frigorífica" to "Investigue não condensáveis e restrições somente após validar as condições de operação.")
        )),
        AdvancedSymptom("Compressor desarma, aquece, consome corrente elevada ou apresenta ruído", "A anormalidade ocorre em um compressor ou em todo o rack?", listOf(
            cause("Problema elétrico de partida ou alimentação",
                "Tensão e corrente" to "Meça tensão sob carga e corrente por fase, observando desequilíbrio e quedas de tensão.",
                "Componentes de partida" to "Verifique contatores, terminais, relés, inversor, cabos e aquecimento de conexões."),
            cause("Proteção térmica, mecânica ou retorno de líquido",
                "Temperatura e lubrificação" to "Verifique superaquecimento, temperatura de descarga, nível e retorno de óleo.",
                "Condição mecânica" to "Investigue ruído, vibração, travamento, válvulas internas e possível retorno de líquido."),
            cause("Operação fora da faixa",
                "Pressões e relação de compressão" to "Avalie sucção, descarga, condensação e setpoints de proteção.",
                "Sequência de operação" to "Verifique se o compressor está sendo solicitado além da capacidade ou com ciclos curtos.")
        )),
        AdvancedSymptom("Falha de óleo, alternância ou controle de capacidade", "Há alarme específico do sistema de óleo ou do controlador?", listOf(
            cause("Baixo nível ou retorno de óleo inadequado",
                "Nível e separador" to "Verifique nível nos compressores, separador, reservatório, diferencial e retorno.",
                "Gerenciamento de óleo" to "Inspecione reguladores, solenoides, filtros e linhas de equalização."),
            cause("Alternância, sequência ou comunicação inadequada",
                "Lógica de alternância" to "Verifique horas de operação, prioridades, estágios e regras de rodízio.",
                "Comunicação" to "Verifique rede, módulos de expansão, endereços e alarmes de comunicação."),
            cause("Unloader ou modulação sem resposta",
                "Comando de capacidade" to "Confirme comandos do controlador e atuação elétrica/pneumática dos unloaders.",
                "Resposta de pressão" to "Compare cada mudança de capacidade com pressão de sucção, corrente e estabilidade.")
        )),
        AdvancedSymptom("Alarmes, leituras incoerentes ou instabilidade operacional", "A leitura foi confirmada com instrumento de referência?", listOf(
            cause("Sensor ou transdutor com falha",
                "Comparação de leitura" to "Compare sensores de pressão e temperatura com instrumentos calibrados.",
                "Integridade do circuito" to "Verifique cabos, conectores, alimentação, curto, circuito aberto e posicionamento."),
            cause("Parâmetros ou lógica de controle inadequados",
                "Setpoints e diferenciais" to "Verifique setpoints, histereses, atrasos, limites de proteção e modo de operação.",
                "Histórico e alarmes" to "Analise tendências, eventos e correlação entre comandos e variações."),
            cause("Condição externa variável",
                "Carga e ambiente" to "Avalie horários, carga térmica, temperatura ambiente e operação dos evaporadores.",
                "Manutenção preventiva" to "Inspecione limpeza, conexões, componentes de desgaste e histórico de intervenções.")
        ))
    ),
    completeScan = listOf(
        scanStep("1. Condições gerais de operação", "Registre demanda, temperaturas, alarmes e número de compressores ativos."),
        scanStep("2. Alimentação elétrica", "Verifique tensão, sequência de fases, disjuntores e conexões com segurança."),
        scanStep("3. Controladores", "Confirme modo, setpoints, saídas, histórico e comunicação."),
        scanStep("4. Sensores", "Compare leituras de pressão e temperatura com instrumentos de referência."),
        scanStep("5. Compressores", "Avalie partida, corrente, temperatura, ruído, alternância e capacidade."),
        scanStep("6. Pressões de operação", "Registre sucção e descarga considerando ambiente, carga e refrigerante."),
        scanStep("7. Condensação", "Verifique condensador, ventiladores, fluxo de ar e controle."),
        scanStep("8. Evaporação", "Avalie carga dos evaporadores, ventilação e distribuição."),
        scanStep("9. Circuito frigorífico", "Inspecione carga, vazamentos, restrições e alimentação de líquido."),
        scanStep("10. Superaquecimento", "Meça e interprete superaquecimento com as demais condições do sistema."),
        scanStep("11. Sub-resfriamento", "Meça sub-resfriamento e valide a condição de carga e da linha de líquido."),
        scanStep("12. Circuito de óleo", "Verifique nível, retorno, separador e gerenciamento de óleo."),
        scanStep("13. Válvulas", "Verifique solenoides, expansão, reguladoras e possíveis travamentos."),
        scanStep("14. Ventiladores", "Confirme ventiladores de condensação e evaporação, comandos e vazão."),
        scanStep("15. Alarmes e proteções", "Revise alarmes, permissivos, pressostatos e proteções térmicas."),
        scanStep("16. Avaliação final", "Consolide medições e trate hipóteses como confirmação apenas após testes adequados.")
    )
)

private fun coldRoomModule(id: String, title: String, frozen: Boolean): AdvancedModule {
    val productText = if (frozen) "congelados" else "resfriados"
    return AdvancedModule(
        id = id,
        title = title,
        symptoms = listOf(
            AdvancedSymptom("Câmara não atinge temperatura ou apresenta temperatura elevada", "A porta permanece fechada e o evaporador possui fluxo de ar?", listOf(
                cause("Carga térmica, porta ou vedação",
                    "Porta e vedação" to "Verifique fechamento, guarnições, cortinas, infiltração de ar e umidade.",
                    "Produtos e operação" to "Avalie quantidade, temperatura de entrada, organização e períodos de abertura."),
                cause("Capacidade frigorífica insuficiente",
                    "Compressor e circuito" to "Verifique partida, capacidade, carga de refrigerante, vazamentos e restrições.",
                    "Condensação" to "Verifique condensador, ventiladores, limpeza e temperatura ambiente."),
                cause("Evaporador ou ventilação comprometidos",
                    "Evaporador" to "Inspecione gelo, sujeira, troca térmica e distribuição de refrigerante.",
                    "Ventiladores" to "Verifique motores, alimentação, sentido de rotação e circulação de ar.")
            )),
            AdvancedSymptom("Temperatura instável, desigual ou recuperação lenta", "A variação coincide com degelo, abertura de porta ou entrada de produtos?", listOf(
                cause("Controle, sensor ou parâmetros inadequados",
                    "Sensor" to "Compare leitura do controlador com instrumento de referência e verifique cabos.",
                    "Controlador" to "Verifique setpoint, diferencial, atrasos, alarmes e programação."),
                cause("Carga térmica e circulação de ar",
                    "Distribuição de ar" to "Verifique obstruções, organização dos produtos e passagem de ar.",
                    "Infiltração" to "Verifique portas, vedação, cortinas e rotina operacional."),
                cause("Ciclo frigorífico instável",
                    "Pressões e expansão" to "Avalie pressões, superaquecimento, alimentação e válvula de expansão.",
                    "Capacidade" to "Verifique ciclos do compressor, proteções e capacidade disponível.")
            )),
            AdvancedSymptom("Temperatura excessivamente baixa ou refrigeração excessiva", "O controlador está solicitando refrigeração fora do ponto esperado?", listOf(
                cause("Setpoint, diferencial ou modo de controle inadequado",
                    "Parâmetros" to "Verifique setpoint, diferencial, modo direct/reverse e funções especiais.",
                    "Sensor de controle" to "Verifique posicionamento, leitura, offset e integridade do sensor."),
                cause("Comando de refrigeração não desliga",
                    "Saída do controlador" to "Verifique relé, contator, solenoide e comando do compressor."),
                cause("Válvula ou circuito com funcionamento irregular",
                    "Alimentação do evaporador" to "Avalie válvula solenoide, expansão e condição de alimentação.")
            )),
            AdvancedSymptom("Evaporador congelado, ventilação insuficiente ou bloqueio de ar", "Há gelo visível ou ventiladores parados?", listOf(
                cause("Degelo insuficiente ou inexistente",
                    "Início e término do degelo" to "Verifique programação, sensor de fim, temporização e comandos.",
                    "Resistências" to "Verifique continuidade e alimentação das resistências somente com procedimentos seguros."),
                cause("Ventiladores e circulação de ar",
                    "Motores" to "Verifique alimentação, rotação, travamentos e atraso de ventiladores.",
                    "Passagem de ar" to "Remova obstruções e avalie produtos, aletas e defletores."),
                cause("Dreno e umidade", "Drenagem" to "Verifique dreno congelado ou obstruído, sifão, aquecimento e acúmulo de água.")
            )),
            AdvancedSymptom("Degelo ou drenagem inadequados", "O degelo inicia, termina e drena no tempo esperado?", listOf(
                cause("Programação ou controle de degelo", "Controlador" to "Verifique tipo, intervalo, duração máxima, término e exclusões de alarme."),
                cause("Sensor ou resistência de degelo", "Componentes" to "Verifique posição e leitura do sensor, continuidade e alimentação da resistência."),
                cause("Dreno congelado, obstruído ou com água acumulada", "Drenagem" to "Verifique inclinação, obstruções, aquecimento do dreno e escoamento.")
            )),
            AdvancedSymptom("Compressor não parte, desarma, opera continuamente ou cicla em excesso", "A falha é elétrica, de proteção ou decorrente da demanda frigorífica?", listOf(
                cause("Alimentação e componentes elétricos", "Partida" to "Verifique tensão, contatores, relés, cabos, corrente e proteção térmica."),
                cause("Pressões ou circuito fora da faixa", "Proteções" to "Verifique pressostatos, carga, restrições, condensação e retorno de líquido."),
                cause("Capacidade ou carga térmica incompatível", "Operação" to "Verifique ciclos, dimensionamento, portas, produtos e condição do evaporador.")
            )),
            AdvancedSymptom("Alarmes, falha de controlador, sensor ou elétrica", "O alarme foi confirmado pela medição e pelo histórico?", listOf(
                cause("Sensor desconectado, em curto ou com leitura incorreta", "Sensores" to "Verifique resistência, cabos, conectores, posição e instrumento de referência."),
                cause("Controlador ou comunicação", "Controle" to "Verifique energização, display, parâmetros, saídas e comunicação quando aplicável."),
                cause("Falha elétrica local", "Instalação" to "Inspecione disjuntores, conexões, fusíveis, relés e continuidade com segurança.")
            ))
        ),
        completeScan = listOf(
            scanStep("1. Temperatura e condição operacional", "Registre temperaturas, produto, portas e condições de uso da câmara de $productText."),
            scanStep("2. Controlador", "Verifique modo, setpoints, alarmes, degelo e saídas."),
            scanStep("3. Sensores", "Compare leituras e verifique cabos, conectores e posicionamento."),
            scanStep("4. Alimentação elétrica", "Verifique proteção, tensão, conexões e comandos com segurança."),
            scanStep("5. Compressor", "Avalie partida, corrente, proteções, ciclos e capacidade."),
            scanStep("6. Pressões", "Registre pressões com contexto de ambiente, carga e refrigerante."),
            scanStep("7. Circuito frigorífico", "Verifique carga, vazamentos, restrições, líquido e expansão."),
            scanStep("8. Evaporador", "Avalie troca térmica, gelo, aletas e distribuição."),
            scanStep("9. Ventiladores", "Verifique alimentação, rotação, atraso e circulação de ar."),
            scanStep("10. Formação de gelo", "Investigue gelo em evaporador, dreno e pontos de infiltração."),
            scanStep("11. Degelo", "Verifique início, término, frequência, temporização e comando."),
            scanStep("12. Resistências de degelo", "Quando aplicável, verifique continuidade e alimentação com segurança."),
            scanStep("13. Drenagem", "Verifique obstruções, aquecimento, escoamento e água acumulada."),
            scanStep("14. Porta e vedação", "Avalie fechamento, guarnições, cortinas e infiltração."),
            scanStep("15. Carga térmica", "Avalie produto, rotinas de acesso e condições ambientais."),
            scanStep("16. Circulação de ar", "Verifique distribuição, organização de produtos e obstruções."),
            scanStep("17. Avaliação final", "Consolide os achados e confirme causas por medições adicionais antes de concluir.")
        )
    )
}

val frozenRoomDiagnosticModule = coldRoomModule("frozen_room", "Câmara de Produtos Congelados", true)
val chilledRoomDiagnosticModule = coldRoomModule("chilled_room", "Câmara de Produtos Resfriados", false)

fun advancedModuleById(id: String): AdvancedModule = when (id) {
    rackDiagnosticModule.id -> rackDiagnosticModule
    frozenRoomDiagnosticModule.id -> frozenRoomDiagnosticModule
    chilledRoomDiagnosticModule.id -> chilledRoomDiagnosticModule
    else -> rackDiagnosticModule
}
