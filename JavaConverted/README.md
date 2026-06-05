# Java Conversion

This folder is a Java port of the .NET training/demo repository. The original C# projects remain unchanged.

## Modules

- `machinelearning-class`: Java versions of the ML.NET labs using local Java implementations for regression, clustering, simple classification, one-hot encoding, bag-of-words, TF-IDF, and hashing embeddings.
- `azure-ai-guardrail`: Java `HttpClient` version of the Azure AI Content Safety guardrail calls.
- `generic-ai-client`: Generic semantic-search/chat demo using local hashing embeddings and OpenAI HTTP calls.
- `mcp-server-java`: Stdio greeting-tool server equivalent.
- `mcp-client-java`: Greeting-tool client equivalent.
- `web-server-java`: Minimal Java HTTP server replacing the ASP.NET MVC starter app.

## Build

```powershell
cd JavaConverted
mvn test
```

## Run Examples

```powershell
mvn -pl machinelearning-class exec:java -Dexec.mainClass=com.genzeon.aideveloper.ml.MachineLearningClassApp -Dexec.args=lab11
mvn -pl azure-ai-guardrail exec:java -Dexec.mainClass=com.genzeon.aideveloper.guardrail.AzureAiGuardrailApp
mvn -pl web-server-java exec:java -Dexec.mainClass=com.genzeon.aideveloper.web.WebServerJavaApp
```

The conversion intentionally avoids hiding .NET-only APIs behind fake equivalents. ML.NET AutoML/model serialization, SQL Server VECTOR parameters, Semantic Kernel interfaces, and official MCP SDK plumbing are represented with Java-native demo equivalents or standard HTTP/stdio code.
