# FernandoHataPerrone_AtiviadePatterns

Atividade individual de Design Patterns com 3 padrões:

- Criacional: Factory Method
- Estrutural: Adapter
- Comportamental: Strategy

## Padrões implementados

### Factory Method

Sistema de notificações com interface `Notification`, classes concretas para Email, SMS e Push Notification, uma factory abstrata `NotificationFactory` e factories concretas para cada tipo de notificação.

### Adapter

Sistema novo usa a interface `Logger`, mas a biblioteca legada usa `LegacyLogger`. A classe `LegacyLoggerAdapter` adapta as chamadas `info` e `error` para o método `log` do legado.

### Strategy

Carrinho com subtotal e estratégias de desconto: sem desconto, desconto percentual e desconto fixo. A estratégia pode ser trocada em tempo de execução usando `setDiscountStrategy`.

## Como executar

Compile os arquivos:

```bash
javac *.java
```

Execute o programa principal:

```bash
java Main
```

## Saída esperada

```text
EmailFactory enviando: "Bem-vindo ao sistema!"
SMSFactory enviando: "Bem-vindo ao sistema!"
PushFactory enviando: "Bem-vindo ao sistema!"
[INFO] Iniciando aplicação
[ERROR] Falha ao conectar no banco
Total (sem desconto): 200.0
Total (10%): 180.0
Total (-20): 180.0
Total (-250, mínimo 0): 0.0
```
