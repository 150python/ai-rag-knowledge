package cn.bugstack.knowledge.test;

import io.modelcontextprotocol.client.McpSyncClient;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Arrays;
import java.util.List;


@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest
public class MCPTest {

    @Resource
    private ChatClient.Builder chatClientBuilder;

    @Autowired
    private ToolCallbackProvider tools;

    @Resource(name = "mcpSyncClients")
    private List<McpSyncClient> mcpClients;

    private ChatClient createChatClient() {
        // Builder 是共享的，每次在副本上注册工具，避免跨测试累积。
        return chatClientBuilder.clone()
                .defaultTools(tools)
                .defaultOptions(OpenAiChatOptions.builder()
                        .model("gpt-6.1-sol")
                        .build())
                .build();
    }

    @Test
    public void test_tool() {
        String userInput = "有哪些工具可以使用";
        var chatClient = createChatClient();

        System.out.println("\n>>> QUESTION: " + userInput);
        System.out.println("\n>>> ASSISTANT: " + chatClient.prompt(userInput).call().content());
    }

    @Test
    public void test() {
        String userInput = "获取电脑配置 在 C:/Users/Administrator/Desktop 文件夹下，创建 电脑.txt 把电脑配置写入 电脑.txt";

        var chatClient = createChatClient();

        System.out.println("\n>>> QUESTION: " + userInput);
        System.out.println("\n>>> ASSISTANT: " + chatClient.prompt(userInput).call().content());
    }


    @Test
    public void test_saveArticle() {
        var saveArticle = Arrays.stream(tools.getToolCallbacks())
                .filter(tool -> tool.getName().endsWith("saveArticle"))
                .findFirst()
                .orElseThrow(() -> new AssertionError("MCP 未注册 saveArticle"));

        String userInput = """
            写一篇互联网大厂 Java 面试故事。面试官严肃，候选人谢飞机幽默。
            安排三轮，每轮三个问题，围绕同一个业务场景，从 Java 集合、JVM、
            并发、Spring、数据库等主题中选题。把答案和解析统一放在文末。
            正文用 Markdown，约 1200 字。提供标题、最多五个标签和简述。
            写完后调用 saveArticle 公开发布一次，creation_statement 填 1。
            返回 CSDN 给出的文章 ID；如果失败，原样报告错误。
            """;

        var reply = chatClientBuilder.clone()
                .defaultTools(saveArticle)
                .defaultOptions(OpenAiChatOptions.builder().model("gpt-6.1-sol").build())
                .build()
                .prompt(userInput)
                .call()
                .content();

        System.out.println(reply);
    }

}
