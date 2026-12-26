package cn.bugstack.knowledge.test;


import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;



@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest
public class MCPTest {


    @Resource
    private ChatClient chatClient;



    @Test
    public void test_tool() {
        String userInput = "有哪些工具可以使用";

        System.out.println("\n>>> QUESTION: " + userInput);
        System.out.println("\n>>> ASSISTANT: " + chatClient.prompt(userInput).call().content());

    }

    @Test
    public void test() {
        String userInput = "获取电脑配置 在 C:/Users/Administrator/Desktop 文件夹下，创建 电脑.txt 把电脑配置写入 电脑.txt";
        System.out.println("\n>>> QUESTION: " + userInput);
        System.out.println("\n>>> ASSISTANT: " + chatClient.prompt(userInput).call().content());
    }


    @Test
    public void test_saveArticle() {
        String userInput = """
            写一篇互联网大厂 Java 面试故事。面试官严肃，候选人谢飞机幽默。

            安排三轮面试，每轮三个问题，从 Java 集合、JVM、JUC、线程池、
            Spring、Redis、MySQL、消息队列等主题中选题。
            围绕同一个业务场景循序渐进。谢飞机可以答对简单题，
            遇到难题时回答得不完整。最后面试官让他回去等通知。

            正文用 Markdown，约 1200 字。把答案和技术点解析统一放在文末。
            提供文章标题、用英文逗号分隔的标签（最多五个）和一段简述。

            写完后，调用 CSDN 的 saveArticle 工具一次，直接公开发布，
            creation_statement 填 1。请只调用这个工具。
            成功后返回 CSDN 给出的文章 ID；失败时显示工具返回的具体错误。
            """;

        String reply = chatClient.prompt(userInput).call().content();

        System.out.println("\n>>> ASSISTANT: " + reply);
    }

}
