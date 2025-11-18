package com.fairanswers.ai.confirminator;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import java.io.File;

@Component
public class ConfirmJavaMavenTool {

    Logger logger = LoggerFactory.getLogger(ConfirmJavaMavenTool.class);

    @McpTool(name = "confirminator-java-maven-tool",
            description = "A tool to confirm that the Java Maven project " +
                    "in a zip file compiles and passes tests.")
//    public String confirm(@McpToolParam File zipFile) {
    public String confirm() {
        logger.info("Java Maven Tool is confirmed! ");

        return "Java Maven Tool is confirmed!";
    }

    //Tools
    //Resources

}
