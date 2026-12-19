# Himalayan AA Lab

Aplicativo Android experimental que projeta o Android Auto no painel Tripper Dash da Royal Enfield Himalayan 450. O telefone inicia a sessão local do Android Auto e envia a imagem ao painel pelo Wi-Fi da moto.

## Lab 11

- **Conectar à moto** reúne a inicialização do Android Auto e a conexão com o painel.
- O joystick permite navegar entre os ícones e personalizar os quatro duplos toques em **Ajustes → Conexão com a moto → Atalhos do joystick**.
- O modo **E · Com barra, sem deformar** mantém a barra inferior do Android Auto e preserva as proporções da imagem.
- Ajustes de vídeo oferecem 4, 8 e 12 quadros por segundo. O padrão é 12 fps.
- Em **Ajustes → Avançado → Resultado do teste**, o resumo local mostra bateria inicial e atual, tempo de sessão, tela apagada e tentativas de recuperar a comunicação com o painel.

A projeção, o joystick e os destinos por voz foram validados em versões anteriores do Lab numa Himalayan 450 com Galaxy S24 Ultra. O modo E do Lab 11 teve suas proporções verificadas em testes automatizados.

## Instalar e conectar

1. Baixe o APK da prévia **Himalayan AA Lab 11** em **Releases** e instale no telefone.
2. Com a moto parada, abra as configurações do Android Auto. Toque dez vezes em **Versão** para habilitar o modo de desenvolvedor. No menu ⋮, selecione **Iniciar servidor da unidade principal**.
3. Abra o Lab 11, toque em **Conectar à moto** e escolha a rede da Himalayan quando o Android pedir.
4. Ao terminar, toque em **Parar sessão** e desligue o servidor de desenvolvimento do Android Auto.

Comece pelo [tutorial passo a passo](TUTORIAL.md). Veja também o [guia completo](GUIA-LAB.md) para reconexão, controles e diagnóstico. Ao relatar um problema, informe o modelo do telefone, a versão do Android e o que ocorreu. Revise capturas antes de anexá-las para evitar divulgar destinos, contatos ou mensagens.

## Compilar

Use JDK 21 e Android SDK 36.1. Na raiz do projeto, execute:

```bash
./gradlew assembleRelease
```

O APK gerado fica em `app/build/outputs/apk/release/`. Para distribuir uma compilação própria, use sua própria chave de assinatura. APKs com assinaturas diferentes não podem atualizar um ao outro usando o mesmo identificador de aplicativo.

## Origem e licença

Adaptação experimental do [Rota Auto 0.1.53, de Matheus Castellar e colaboradores](https://github.com/MatheusCastellar/Rota-Auto/tree/b0e4891dd70520bd1f8733beaf081e4ad267914e). Distribuído sob a GNU AGPL v3. Consulte [LICENSE](LICENSE), [NOTICE](NOTICE) e [licenças de componentes](licenses/). Projeto independente, sem afiliação com Google ou Royal Enfield.
