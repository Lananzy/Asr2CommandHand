package com.nwh.ai.service.command;

import com.nwh.framework.util.response.ResponseEntity;
import dev.langchain4j.data.document.Metadata;

public interface CommandHandler {
    ResponseEntity execute(Metadata metadata, String voiceInput);
}
