package com.artemis.shared.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.commonmark.node.Node;
import org.commonmark.parser.Parser;
import org.commonmark.renderer.html.HtmlRenderer;


public class VoiceUtil {
    public static javax.sound.sampled.AudioFormat getDefaultFormat() {
        return new javax.sound.sampled.AudioFormat(16000, 16, 1, true, false);
    }
}