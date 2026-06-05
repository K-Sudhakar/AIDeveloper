# Conversion Notes

## Project Mapping

- `MachinelearningClass` -> `machinelearning-class`
- `AzureAIGuardRail` -> `azure-ai-guardrail`
- `GenericEmbeddingClient`, `EmbeddingGenerationClient`, `GenericChatClient` -> `generic-ai-client`
- `MCPServerDotNet` -> `mcp-server-java`
- `MCPClient` -> `mcp-client-java`
- `DotnetMCPServer` -> `web-server-java`

## Intentional Changes

The C# repo uses ML.NET, AutoML, Semantic Kernel, OpenAI .NET SDK, SQL Server VECTOR parameters, Parquet readers, ASP.NET MVC, and the .NET MCP SDK. The Java conversion keeps the same demos and entry points where practical, but avoids pretending those APIs are syntax-convertible.

The Java `machinelearning-class` module implements local versions of regression, clustering, classification, one-hot encoding, bag-of-words, TF-IDF, and hashing embeddings with standard Java.

For production parity, add dedicated Java libraries:

- ONNX Runtime Java for ONNX model execution.
- Spring Boot for a full ASP.NET MVC replacement.
- Azure SDK for Java if you want typed Content Safety clients instead of direct REST calls.
- A Java MCP SDK or Spring AI MCP when you want official MCP protocol handling.
- JDBC SQL Server driver for database-backed vector search.
