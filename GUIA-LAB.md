# Himalayan AA Lab 11 · teste no Galaxy S24 Ultra

Este é um receptor experimental independente do Himalayan Duo 1.5. Usa o servidor de desenvolvimento do Android Auto no próprio celular e envia vídeo pela rede Wi-Fi do Tripper Dash. Não é certificado pelo Google ou pela Royal Enfield. Não substitui o aplicativo original, não importa dados dele e não inclui seus modos de GPX. A instalação tem o identificador com.wayfindr.himalayanaalab11.

## Lab 11 · joystick e ícones

O Lab 11 instala ao lado do Lab 10. Toque em Parar no Lab 10 antes de conectar o novo aplicativo. Autorize o Lab 11 e selecione a moto novamente na primeira conexão. A recuperação automática tenta restabelecer uma sessão ativa em falhas temporárias. Ligar a moto por si só não inicia o aplicativo.

Em Ajustes → Conexão com a moto, **Controle giratório dos ícones** já vem ligado. Ele substitui os perfis enquanto estiver ativo. Desligue para recuperar os comandos tradicionais. O Android Auto controla o destaque e quais itens aceitam foco.

Em **Ajustes → Conexão com a moto**, abra **Atalhos do joystick**. As quatro direções aparecem juntas. Selecione as ações e toque em **Salvar**. **Restaurar padrões** preenche as ações originais para você revisar antes de salvar. Esses atalhos se aplicam ao controle giratório. Escolher **Desativado** deixa o toque simples imediato.

Com a moto parada e o mapa visível, faça este teste.

1. Toque duas vezes para baixo para abrir os aplicativos. Use dois movimentos separados, com cerca de 250 a 350 ms entre eles. O prazo é de 420 ms.
2. Mova para a direita para avançar um item e para a esquerda para voltar um item. Confira se o destaque muda. Cima e baixo continuam enviando comandos direcionais para testar a mudança de grupo, com intervalo de meio segundo para evitar os atalhos.
3. Confirme com um toque central ou dois para a direita. Dois para a esquerda enviam Voltar. Dois para cima chamam o assistente. A esquerda e a direita aguardam até 420 ms para distinguir o toque simples do duplo. O botão Home físico continua sob controle da Royal.
4. Se faltar uma direção, compare com o menu Música da moto. O mapa não tem código exclusivo conhecido para cima. O centro pode mudar o modo do painel. Se faltar resposta, compare com a bolinha ligada como indicado na seção 2.
5. Aguarde dois segundos e copie o resumo. Mapa e Interno separam os códigos que chegaram ao Lab. Um toque duplo reconhecido soma dois eventos. O resumo separa os eventos recebidos do joystick e os comandos que a ponte aceitou ou recusou. Estar na fila não confirma que o Android Auto executou a ação. Informe qual ícone ficou destacado.


## Antes de começar

Mantenha a moto estacionada durante todo o teste. Encerre a conexão do Duo, do aplicativo da Royal Enfield e de outros receptores. Evite outra sessão Android Auto sem fio. Mantenha o telefone desbloqueado no início. Não é preciso ativar depuração USB, usar root ou ligar cabo para esta experiência. Se o sistema bloquear o APK, não desative as proteções do telefone.

O servidor de desenvolvimento deve ficar ligado só durante o teste. O receptor usa uma conexão local em 127.0.0.1 e não valida a identidade do servidor local por um certificado exclusivo. Use apenas em um celular confiável. O Android Auto pode exibir informações de mensagens, chamadas, música e localização. Não compartilhe uma foto com dados pessoais visíveis.

## 1 · Verificar o Android Auto antes de conectar à moto

1. Instale o APK e abra Himalayan AA Lab 11. No Tutorial da tela Conectar, toque em Abrir configurações do Android Auto. Se necessário, procure Android Auto nas Configurações do Samsung, em Dispositivos conectados.
2. Na parte inferior da tela do Android Auto, toque dez vezes em Versão ou Informações da versão e permissões. Confirme a ativação do modo de desenvolvedor do Android Auto.
3. No menu ⋮ da tela principal de configurações do Android Auto, escolha Iniciar servidor da unidade principal ou opção equivalente. Se o menu já oferecer parar o servidor, ele está iniciado.
4. Volte ao Lab e toque em **Conectar à moto**. Para testar só a prévia, use Ajustes → Conexão com a moto → Ligar Android Auto. Responda aos avisos de configuração do Google. Notificações servem para acompanhar o serviço. Microfone e Bluetooth se relacionam ao áudio e ao assistente. Você pode começar o teste de vídeo sem usar comandos de voz.
5. Aguarde até 30 segundos. Procure na prévia a interface interativa do Android Auto e veja se Vídeo AA aumenta. Abra Maps ou YouTube Music pela prévia. A prévia de personalização estática da aba Painel não comprova projeção. Se nada chegar, anote o erro e confirme se o servidor está ligado antes de testar a moto.

## 2 · Verificar a transmissão para a Himalayan

1. Mantenha Wi-Fi e localização ligados, com dados móveis disponíveis para os mapas. Ative a conexão do painel da moto. No Lab, toque em **Conectar à moto**, autorize dispositivos próximos e localização precisa para localizar a rede da moto e selecione a rede RE_ correspondente. Nas tentativas seguintes, use Reconectar Moto.
2. Observe se aparece no painel a mesma interface da prévia. Teste o joystick, Maps e YouTube Music. Os apps disponíveis dependem do Android Auto e da conta. A saída de áudio padrão usa o celular. O Lab não inclui um serviço de música.
3. Se a imagem funcionar mas o joystick não controlar o mapa, abra Painel → Navegação no painel e desative temporariamente **Ocultar bola de direções da Royal**. O círculo pode reaparecer. Compare com a opção ligada.
4. Comece com a configuração padrão de 12 fps e 200 kb/s. Se houver travamentos, experimente 4 fps em Ajustes → Vídeo. Anote qual alternativa funcionou.

### Barra visível com imagem proporcional

Em **Painel → Imagem e enquadramento**, escolha **E · Com barra, sem deformar**. O modo E mostra a imagem inteira do Android Auto, incluindo a barra inferior, e mantém as proporções dentro da área útil do painel. Confira o encaixe na prévia e na moto parada.

## 3 · Tela apagada e resultado

1. Com a imagem funcionando, bloqueie o S24 Ultra pelo botão lateral por 30 segundos. Observe a moto. Desbloqueie e espere dois segundos. O Lab 11 usa o estado da tela principal do Samsung. A tela ambiente (Always On Display) fica fora da contagem. A opção Tela preta mantém a tela ligada e serve como teste separado.
2. Em **Ajustes → Avançado → Resultado do teste**, toque em **Copiar resumo** e cole o texto na conversa. Copie antes de encerrar o serviço. O resumo é local e não inclui nome da rede, destinos, áudio ou mensagens. A contagem no escuro considera intervalos completos de medição de aproximadamente um segundo. O total de comandos conta ações reconhecidas, não todos os toques físicos.
3. Informe também se a prévia apareceu, se o painel mostrou a imagem, se continuou funcionando com o celular bloqueado e se o joystick funcionou. Se houver erro, transcreva só a mensagem relevante.
4. Toque em **Parar** no Lab. Volte ao menu ⋮ do Android Auto e escolha **Parar servidor da unidade principal**. Se desejar, saia do modo de desenvolvedor do Android Auto. Para voltar ao Duo, reabra a conexão nele.

### Comparar o consumo

Use duas sessões de pelo menos 30 minutos em condições semelhantes, com o telefone fora do carregador e a tela física apagada. Use o mesmo aplicativo de navegação e mantenha o áudio e o brilho do painel iguais. Copie o resumo ao final de cada sessão para registrar a bateria inicial e atual, a duração e os limites de vídeo usados. Se houver carregamento detectado ou dois limites de vídeo no mesmo resumo, repita a sessão em condições constantes. Comece com 12 fps e repita com 4 fps em Ajustes → Vídeo. Compare a queda de bateria e verifique se a atualização do mapa a 4 fps continua confortável. A porcentagem do telefone mede o consumo total do aparelho e arredonda em pontos inteiros.

### Leitura dos indicadores

- Vídeo AA em zero indica que o Lab ainda não recebeu imagens decodificadas. Confira o servidor e a configuração inicial do Android Auto.
- Vídeo AA e saída aumentando sem pacotes indica que o vídeo está sendo preparado, mas a transmissão para a moto ainda não foi confirmada.
- Pacotes aumentando sem respostas indica que falta confirmação do painel. Confira a rede, a sessão e a imagem.
- Respostas mostram atividade do decodificador do painel. Só a observação do display confirma o enquadramento e a fluidez. A ausência de quadros novos em uma tela estática não é prova isolada de desconexão.

## Código e licença

Adaptação de [Rota Auto 0.1.53, de Matheus Castellar e colaboradores](https://github.com/MatheusCastellar/Rota-Auto/tree/b0e4891dd70520bd1f8733beaf081e4ad267914e), sob GNU AGPL v3. A distribuição inclui código correspondente, LICENSE, NOTICE e licenças de componentes. A chave de interoperabilidade pública em res/raw é do protocolo original. A chave de assinatura privada do APK não acompanha o projeto.

Alterações do Lab 1 em 17/12/2026 incluem pacote e identificação separados, tela de resultados com contadores de quadros e respostas com a tela apagada, remoção da verificação de atualizações e da permissão de instalação de pacotes. Os documentos README originais descrevem o projeto base. Para compilar, use JDK 21, Android SDK 36.1 e Gradle Wrapper com ./gradlew assembleRelease. Assine o APK resultante com sua chave. Uma compilação própria com outra assinatura exige instalação separada.

## Testar a recuperação

Com a moto parada e uma projeção ativa, desligue e religue o painel. Observe se o Lab detecta a perda, volta a procurar a moto salva e retoma a projeção. Repita com o celular bloqueado. O resumo registra tentativas de recuperação da sessão com o painel. Reconexões do Wi-Fi têm estado separado na tela do app. Use Parar para encerrar a sessão e cancelar as tentativas.
