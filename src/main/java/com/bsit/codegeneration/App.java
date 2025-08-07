package com.bsit.codegeneration;

import com.bsit.codegeneration.db.YamlParser;

public class App {
    public static void main( String[] args ) throws Exception{
        YamlParser yamlParser =new YamlParser();
        yamlParser.generate();
        System.out.println("Yaml parser generate method called");
      }
}
