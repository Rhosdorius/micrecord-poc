package com.sunnygro.tests;

import org.junit.jupiter.api.Test;

import com.sunnygro.base.PlaywriteBase;
import com.sunnygro.pages.TextToSpeechPage;

public class TextToSpeechTest extends PlaywriteBase {

    @Test
    public void testTextToSpeechConversion() {
        TextToSpeechPage ttsPage = new TextToSpeechPage(page);
        ttsPage.open();

        ttsPage.enterText("Hello my nickname is Sunnygro");
        ttsPage.clickConvertButton();

        page.waitForFunction("() => window.speechSynthesis.speaking === true");

        assert (ttsPage.isSpeaking());

        page.waitForFunction("() => window.speechSynthesis.speaking === false");
    }

    @Test
    public void testTextToSpeechWithEmptyInput() {
        TextToSpeechPage ttsPage = new TextToSpeechPage(page);
        ttsPage.open();

        ttsPage.clickConvertButton();
        page.waitForTimeout(3000);

        assert (!ttsPage.isSpeaking());
    }

    @Test
    public void testSpamClick() {
        TextToSpeechPage ttsPage = new TextToSpeechPage(page);
        ttsPage.open();

        ttsPage.enterText("Hello my nickname is Sunnygro");
        for (int i = 0; i < 5; i++) {
            ttsPage.clickConvertButton();
        }

        page.waitForFunction("() => window.speechSynthesis.speaking === true");

        assert (ttsPage.isSpeaking());
        assert (!ttsPage.hasPendingSpeech());

        page.waitForFunction("() => window.speechSynthesis.speaking === false");
    }

}
