package com.practica.ahorcado.bdd;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;

/** Ejecuta las especificaciones de src/test/resources/features. */
@Suite
@IncludeEngines("cucumber")
@SelectPackages("features")
@ConfigurationParameter(key = "cucumber.glue", value = "com.practica.ahorcado.bdd")
@ConfigurationParameter(key = "cucumber.plugin", value = "pretty, summary")
public class EjecutarCucumberTest {
}
