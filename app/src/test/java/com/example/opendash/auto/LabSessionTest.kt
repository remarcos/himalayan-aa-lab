package com.example.opendash.auto

import org.junit.Test
import org.junit.Assert.*

class LabSessionTest {
    @Test fun reportsBatteryAndFlagsChangesDuringComparison() {
        val session = LabSession()
        val unavailable = session.sample(0, false, 0, 0, 0, 0, Int.MIN_VALUE, false, 12)
        assertFalse(unavailable.contains("Bateria do telefone"))
        session.sample(1000, true, 10, 8, 20, 0, 76, true, 12)
        val report = session.sample(31000, true, 30, 25, 40, 0, 74, false, 4)
        assertTrue(report.contains("inicial 76% · atual 74%"))
        assertTrue(report.contains("Carregamento detectado"))
        assertTrue(report.contains("12 e 4 fps"))
        assertTrue(report.contains("Tempo da sessão · 31 s"))
    }

    @Test fun screenOffExcludesTransitions() {
        val session = LabSession()
        session.sample(0,false,10,6,0,0)
        session.sample(1000,true,20,12,100,7)
        session.sample(2000,true,32,22,130,14)
        session.command()
        val report = session.sample(3000,false,40,30,200,21)
        assertTrue(report.contains("Tela apagada: 1 s · 12 quadros AA · 7 respostas"))
        assertTrue(report.contains("Comandos recebidos: 1"))
        assertTrue(report.contains("Vídeo AA: 40 quadros"))
    }
    @Test fun restartDoesNotProduceNegativeCounters() {
        val session = LabSession()
        session.sample(0,true,35,33,240,12)
        val report = session.sample(1000,true,0,0,0,0)
        assertTrue(report.contains("1 s · 0 quadros AA · 0 respostas"))
    }
    @Test fun mapsRotaryAndConfirmInBothPanelModes() {
        val inputs=TripperControls.bridgeInputs
        val expected = mapOf(
            6 to BikeCommand.AA_UP, 7 to BikeCommand.AA_DOWN,
            10 to BikeCommand.AA_PREVIOUS_ITEM, 9 to BikeCommand.AA_NEXT_ITEM,
            5 to BikeCommand.AA_ENTER, 19 to BikeCommand.AA_NEXT_ITEM,
            20 to BikeCommand.AA_PREVIOUS_ITEM, 21 to BikeCommand.AA_DOWN,
            24 to BikeCommand.AA_ENTER
        )
        for ((code, command) in expected)
            assertEquals(command, LabIcons.command(inputs.getValue(code), false))
    }
    @Test fun shortcutSettingsUseDefaultsAndShareMapDirections() {
        assertEquals(LabIcons.shortcutKey(TripperControls.Action.LEFT), LabIcons.shortcutKey(TripperControls.Action.MAP_LEFT))
        assertEquals(BikeCommand.BACK, LabIcons.shortcut(TripperControls.Action.MAP_LEFT, "invalid"))
        assertEquals(BikeCommand.PLAY_PAUSE, LabIcons.shortcut(TripperControls.Action.MAP_DOWN, "PLAY_PAUSE"))
        assertEquals(BikeCommand.NONE, LabIcons.shortcut(TripperControls.Action.RIGHT, "NONE"))
    }

    @Test fun gesturesDoNotLeakSingles() {
        for ((code,expected) in mapOf(6 to BikeCommand.VOICE,7 to BikeCommand.AA_APPS,9 to BikeCommand.AA_ENTER,19 to BikeCommand.AA_ENTER,10 to BikeCommand.BACK,20 to BikeCommand.BACK,21 to BikeCommand.AA_APPS)) {
            val a=TripperControls.bridgeInputs.getValue(code)
            val g=BikeButtonGestures(LabIcons.WINDOW)
            fun tap(t:Long)=g.press(a,t,LabIcons.command(a,false),LabIcons.command(a,true))
            assertTrue(tap(0).isEmpty())
            assertEquals(listOf(expected),tap(270))
            assertTrue(g.flush(900).isEmpty())
            tap(1000)
            assertEquals(listOf(LabIcons.command(a,false)),g.flush(1420))
        }
    }
    @Test fun separatesContexts() {
        val s=LabSession()
        s.command(TripperControls.Action.MAP_LEFT)
        s.command(TripperControls.Action.LEFT)
        val report=s.sample(100,false,0,0,0,0)
        assertTrue(report.contains("Mapa · Esquerda × 1"))
        assertTrue(report.contains("Interno · Esquerda × 1"))
    }
}
