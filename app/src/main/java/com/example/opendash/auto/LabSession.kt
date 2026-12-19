package com.example.opendash.auto

/** Counters only. No raw events or identifying information in the clipboard summary. */
internal class LabSession {
    private var firstSampleMs: Long? = null
    private var initialBatteryPercent: Int? = null
    private var chargingObserved = false
    private val fpsSettings = linkedSetOf<Int>()
    private var previous = 0L
    private var previousOff = false
    private var previousAck = 0L
    private var lastTime = -1L
    private var darkMs = 0L
    private var darkReceived = 0L
    private var darkAck = 0L
    private var total = 0L
    private var panelRetries = 0
    @Synchronized fun panelRetry() { panelRetries++ }

    private var controls = 0
    private val counts = linkedMapOf<String,Int>()
    private val queued = linkedMapOf<BikeCommand, Int>()
    private val rejected = linkedMapOf<BikeCommand, Int>()

    @Synchronized fun dispatch(command: BikeCommand, accepted: Boolean) {
        val results = if (accepted) queued else rejected
        results[command] = (results[command] ?: 0) + 1
    }

    @Synchronized fun command(action: TripperControls.Action? = null) {
        controls++
        if (action != null) {
            val name = if (action.outside) "Mapa · " + action.label else "Interno · " + action.label
            counts[name] = (counts[name] ?: 0) + 1
        }
    }
    @Synchronized fun sample(
        now: Long, screenOff: Boolean, frames: Long, output: Long, packets: Long, ack: Long,
        batteryPercent: Int? = null, charging: Boolean = false, configuredFps: Int? = null
    ): String {
        val startedAt = firstSampleMs ?: now.also { firstSampleMs = it }
        val currentBattery = batteryPercent?.takeIf { it in 0..100 }
        if (initialBatteryPercent == null) initialBatteryPercent = currentBattery
        chargingObserved = chargingObserved || charging
        configuredFps?.let { fpsSettings.add(it) }
        val batteryStart = initialBatteryPercent
        val batteryReport = if (batteryStart != null && currentBattery != null)
            "\nBateria do telefone · inicial $batteryStart% · atual $currentBattery%" else ""
        val chargingReport = if (chargingObserved) "\nCarregamento detectado durante a sessão" else ""
        val fpsReport = if (fpsSettings.isNotEmpty())
            "\nLimite de vídeo configurado · ${fpsSettings.joinToString(" e ")} fps" else ""

        val received = (frames - previous).coerceAtLeast(0)
        total += received
        if (lastTime >= 0 && previousOff && screenOff) {
            darkMs += (now - lastTime).coerceAtLeast(0)
            darkReceived += received
            darkAck += (ack - previousAck).coerceAtLeast(0)
        }
        previous = frames
        previousAck = ack
        previousOff = screenOff
        lastTime = now
        return "Himalayan AA Lab 11 · sessão\nVídeo AA: $total quadros · saída atual: $output\n"+
            "Pacotes enviados: $packets · respostas do painel: $ack\n"+
            "Comandos recebidos: $controls\nTela apagada: ${darkMs/1000} s · $darkReceived quadros AA · $darkAck respostas" +
            "\nTempo da sessão · ${(now - startedAt).coerceAtLeast(0) / 1000} s" +
            "\nTentativas de recuperar o painel · $panelRetries" +
            batteryReport + chargingReport + fpsReport +
            counts.entries.joinToString("") { "\n${it.key} × ${it.value}" } +
            queued.entries.joinToString("") { "\nNa fila AA · ${it.key.label} × ${it.value}" } +
            rejected.entries.joinToString("") { "\nRecusado pela ponte · ${it.key.label} × ${it.value}" }
    }
}
