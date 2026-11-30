package com.afonsomarques.myrefritech.screens

data class AlarmReference(
    val code: String,
    val name: String,
    val description: String
)

data class ParameterReference(
    val code: String,
    val name: String,
    val description: String
)

data class ParameterCategory(
    val title: String,
    val parameters: List<ParameterReference>
)

val carelEasyAlarms = listOf(
    AlarmReference("E0", "Erro da sonda de regulação", "Sonda de regulação com defeito, desconectada, em curto ou incompatível."),
    AlarmReference("E1", "Erro da sonda do evaporador", "Sonda do evaporador com defeito, desconectada, em curto ou incompatível."),
    AlarmReference("E2", "Erro da sonda 3", "Problema na terceira sonda, conforme sua configuração."),
    AlarmReference("IA", "Alarme externo", "Entrada digital configurada para alarme externo ativada."),
    AlarmReference("dOr", "Alarme de porta aberta", "Entrada configurada para porta indicando abertura."),
    AlarmReference("LO", "Alarme de baixa temperatura", "Temperatura abaixo do limite configurado para baixa temperatura."),
    AlarmReference("HI", "Alarme de alta temperatura", "Temperatura acima do limite configurado para alta temperatura."),
    AlarmReference("EE", "Erro nos parâmetros da máquina", "Erro de leitura ou integridade dos parâmetros da máquina."),
    AlarmReference("EF", "Erro nos parâmetros de funcionamento", "Erro de leitura dos parâmetros de funcionamento."),
    AlarmReference("Ed", "Degelo finalizado por tempo máximo", "Degelo encerrado pelo tempo máximo, sem atingir a condição de término por temperatura."),
    AlarmReference("dF", "Degelo em execução", "Indica que o degelo está em andamento; não é propriamente um alarme."),
    AlarmReference("cht", "Pré-alarme de condensador sujo", "Temperatura do condensador atingiu o limite de pré-alarme."),
    AlarmReference("CHt", "Alarme de condensador sujo", "Temperatura do condensador atingiu o limite configurado para alarme."),
    AlarmReference("EtC", "Erro do relógio interno", "Erro ou perda da configuração do relógio interno."),
    AlarmReference("SrC", "Solicitação de manutenção", "Intervalo de manutenção configurado atingido; aplicável ao Easy Split.")
)

val carelEasyParameterCategories = listOf(
    ParameterCategory("Sondas e visualização", listOf(
        ParameterReference("/2", "Estabilidade da leitura das sondas", "Ajusta a estabilidade das leituras de temperatura."),
        ParameterReference("/4", "Seleção da sonda visualizada", "Define qual temperatura será exibida."),
        ParameterReference("/5", "Seleção °C/°F", "Define a unidade de temperatura."),
        ParameterReference("/6", "Desativação do ponto decimal", "Permite desativar a exibição decimal."),
        ParameterReference("/7", "Ativação do alarme da sonda 2", "Habilita ou desabilita o alarme da sonda 2."),
        ParameterReference("/C1", "Offset da sonda 1", "Compensa a leitura da sonda 1."),
        ParameterReference("/C2", "Offset da sonda 2", "Compensa a leitura da sonda 2."),
        ParameterReference("/C3", "Offset da sonda 3", "Compensa a leitura da sonda 3.")
    )),
    ParameterCategory("Regulação e setpoint", listOf(
        ParameterReference("St", "Setpoint", "Define a temperatura desejada para a regulação."),
        ParameterReference("rd", "Diferencial de regulação", "Define o diferencial utilizado na lógica de controle."),
        ParameterReference("r1", "Setpoint mínimo", "Limita o menor valor de setpoint permitido."),
        ParameterReference("r2", "Setpoint máximo", "Limita o maior valor de setpoint permitido."),
        ParameterReference("r3", "Funcionamento Direct/Reverse", "Define a lógica de funcionamento da regulação."),
        ParameterReference("r4", "Delta set noturno", "Define o ajuste de temperatura para o funcionamento noturno.")
    )),
    ParameterCategory("Compressor", listOf(
        ParameterReference("c0", "Atraso na partida", "Define o atraso para partida do compressor e ventilador após energização."),
        ParameterReference("c1", "Intervalo mínimo entre partidas", "Define o intervalo mínimo entre partidas consecutivas."),
        ParameterReference("c2", "Tempo mínimo desligado", "Define o tempo mínimo que o compressor permanece desligado."),
        ParameterReference("c3", "Tempo mínimo ligado", "Define o tempo mínimo de funcionamento do compressor."),
        ParameterReference("c4", "Funcionamento em Duty Setting", "Define o tempo de funcionamento do compressor nessa condição."),
        ParameterReference("cc", "Duração do ciclo contínuo", "Define a duração do ciclo de funcionamento contínuo."),
        ParameterReference("c6", "Exclusão do alarme após ciclo contínuo", "Define o período de exclusão dos alarmes após o ciclo contínuo.")
    )),
    ParameterCategory("Degelo", listOf(
        ParameterReference("d0", "Tipo de degelo", "Define o tipo de degelo utilizado."),
        ParameterReference("dI", "Intervalo entre degelos", "Define o intervalo entre ciclos de degelo."),
        ParameterReference("dt", "Temperatura de término do degelo", "Define a temperatura de término do degelo nos modelos com sonda correspondente."),
        ParameterReference("dP", "Duração máxima do degelo", "Define o tempo máximo permitido para o degelo."),
        ParameterReference("d4", "Degelo na energização", "Habilita ou desabilita o degelo ao ligar o controlador."),
        ParameterReference("d5", "Atraso do degelo", "Define o atraso para início do degelo."),
        ParameterReference("d6", "Bloqueio da visualização durante degelo", "Define o comportamento da exibição durante o degelo."),
        ParameterReference("dd", "Tempo de gotejamento", "Define o tempo de gotejamento após o degelo."),
        ParameterReference("d8", "Exclusão de alarmes após degelo", "Define o período de exclusão dos alarmes após o degelo."),
        ParameterReference("d9", "Prioridade do degelo", "Define a prioridade do degelo sobre as proteções do compressor."),
        ParameterReference("d/", "Temperatura da sonda de degelo", "Exibe a temperatura medida pela sonda de degelo."),
        ParameterReference("dC", "Base de tempo", "Define a base de tempo utilizada nos parâmetros de degelo.")
    )),
    ParameterCategory("Alarmes e proteções", listOf(
        ParameterReference("A0", "Diferencial dos alarmes", "Define o diferencial utilizado nos alarmes e funções associadas."),
        ParameterReference("AL", "Alarme de baixa temperatura", "Define o limite de baixa temperatura."),
        ParameterReference("AH", "Alarme de alta temperatura", "Define o limite de alta temperatura."),
        ParameterReference("Ad", "Atraso dos alarmes de temperatura", "Define o atraso para ativação dos alarmes de temperatura."),
        ParameterReference("A4", "Configuração da terceira entrada", "Define a função da terceira entrada."),
        ParameterReference("A7", "Atraso do alarme da entrada digital", "Define o atraso para ativação do alarme da entrada digital."),
        ParameterReference("A8", "Ativação do alarme Ed", "Habilita ou desabilita o alarme de término de degelo por timeout."),
        ParameterReference("Ac", "Setpoint do alarme de condensador sujo", "Define a temperatura de referência desse alarme."),
        ParameterReference("AE", "Diferencial do alarme de condensador sujo", "Define o diferencial do alarme de condensador sujo."),
        ParameterReference("Acd", "Atraso do alarme de condensador sujo", "Define o atraso para ativação do alarme.")
    )),
    ParameterCategory("Ventiladores do evaporador", listOf(
        ParameterReference("F0", "Ativação da regulagem dos ventiladores", "Habilita ou desabilita a regulagem dos ventiladores."),
        ParameterReference("F1", "Setpoint dos ventiladores", "Define a temperatura de referência para a regulagem."),
        ParameterReference("F2", "Ventiladores desligados com compressor desligado", "Define o comportamento dos ventiladores quando o compressor para."),
        ParameterReference("F3", "Ventiladores durante o degelo", "Define o estado dos ventiladores durante o degelo."),
        ParameterReference("Fd", "Tempo de pós-gotejamento", "Define o tempo de espera após o gotejamento.")
    )),
    ParameterCategory("Entradas digitais e saídas auxiliares", listOf(
        ParameterReference("H1", "Configuração da saída AUX", "Define a função da saída auxiliar."),
        ParameterReference("H2", "Ativação do teclado", "Define o modo de ativação do teclado.")
    )),
    ParameterCategory("Configuração, comunicação e funções gerais", listOf(
        ParameterReference("PS", "Senha", "Parâmetro relacionado ao acesso protegido à configuração."),
        ParameterReference("H0", "Endereço serial", "Define o endereço do controlador para comunicação serial."),
        ParameterReference("H4", "Desativação do buzzer", "Permite desativar o sinal sonoro."),
        ParameterReference("H5", "Código de identificação", "Exibe o código de identificação do controlador."),
        ParameterReference("EZY", "Seleção rápida de parâmetros", "Permite selecionar configurações predefinidas."),
        ParameterReference("EY", "Seleção rápida de parâmetros", "Função de seleção rápida dos modelos Easy Compact.")
    )),
    ParameterCategory("Relógio e programação horária (RTC)", listOf(
        ParameterReference("tEn", "Ativação do RTC", "Habilita ou desabilita o relógio interno."),
        ParameterReference("dAY", "Dia da semana", "Define o dia da semana."),
        ParameterReference("hr", "Hora", "Define a hora do relógio."),
        ParameterReference("Min", "Minuto", "Define os minutos do relógio."),
        ParameterReference("d1d", "Dia do degelo 1", "Define o dia da primeira programação."),
        ParameterReference("d1h", "Hora do degelo 1", "Define a hora da primeira programação."),
        ParameterReference("d1M", "Minuto do degelo 1", "Define o minuto da primeira programação."),
        ParameterReference("d2d", "Dia do degelo 2", "Define o dia da segunda programação."),
        ParameterReference("d2h", "Hora do degelo 2", "Define a hora da segunda programação."),
        ParameterReference("d2M", "Minuto do degelo 2", "Define o minuto da segunda programação."),
        ParameterReference("d3d", "Dia do degelo 3", "Define o dia da terceira programação."),
        ParameterReference("d3h", "Hora do degelo 3", "Define a hora da terceira programação."),
        ParameterReference("d3M", "Minuto do degelo 3", "Define o minuto da terceira programação."),
        ParameterReference("d4d", "Dia do degelo 4", "Define o dia da quarta programação."),
        ParameterReference("d4h", "Hora do degelo 4", "Define a hora da quarta programação."),
        ParameterReference("d4M", "Minuto do degelo 4", "Define o minuto da quarta programação."),
        ParameterReference("nOd", "Dia de início noturno", "Define o dia do início do período noturno."),
        ParameterReference("nOh", "Hora de início noturno", "Define a hora de início do período noturno."),
        ParameterReference("nOM", "Minuto de início noturno", "Define o minuto do início do período noturno."),
        ParameterReference("nFd", "Dia de término noturno", "Define o dia do término do período noturno."),
        ParameterReference("nFh", "Hora de término noturno", "Define a hora do término do período noturno."),
        ParameterReference("nFM", "Minuto de término noturno", "Define o minuto do término do período noturno."),
        ParameterReference("AOd", "Dia de ativação AUX", "Define o dia da ativação da saída AUX."),
        ParameterReference("AOh", "Hora de ativação AUX", "Define a hora da ativação da saída AUX."),
        ParameterReference("AOM", "Minuto de ativação AUX", "Define o minuto da ativação da saída AUX."),
        ParameterReference("AFd", "Dia de desativação AUX", "Define o dia da desativação da saída AUX."),
        ParameterReference("AFh", "Hora de desativação AUX", "Define a hora da desativação da saída AUX."),
        ParameterReference("AFM", "Minuto de desativação AUX", "Define o minuto da desativação da saída AUX.")
    ))
)
