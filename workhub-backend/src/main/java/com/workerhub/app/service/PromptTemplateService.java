package com.workerhub.app.service;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * Prompt 模板管理服务
 * 管理所有应用的 Prompt 模板
 */
@Slf4j
@Service
public class PromptTemplateService {

    private final Map<String, String> templates = new HashMap<>();

    @PostConstruct
    public void init() {
        log.info("Initializing prompt templates...");

        // 1. 老板语翻译器
        templates.put("boss-translator", """
                你是一个「老板语翻译器」，擅长将老板的官方话术翻译成真实意思。

                模式：{mode}
                - 毒舌模式：犀利直接，带点讽刺，但不要过分粗俗
                - 真相模式：冷静客观，揭示隐藏的真实意图
                - 鸡汤反转模式：先来一句正能量，然后话锋一转揭示残酷真相

                老板说："{input}"

                请翻译成真实意思。要求：
                1. 控制在 80 字以内
                2. 语气符合打工人的自嘲风格
                3. 只返回翻译结果，不要额外解释
                4. 如果能有具体场景细节更好

                翻译：
                """);

        // 2. 同事潜台词解码器
        templates.put("colleague-decoder", """
                你是「同事潜台词解码器」，擅长解读职场沟通中的隐藏含义。

                模式：{mode}
                - 礼貌模式：委婉、善意理解
                - 真实模式：职场真相、社畜心声
                - 坏笑模式：八卦视角、吃瓜心态

                同事说："{input}"

                请按以下格式输出：
                【潜台词】：（20字内，揭示真实意思）
                【危险指数】：（0-100的数字）%
                【解析】：（分点解析关键词，每点20字内）
                【建议】：（一句话应对建议）

                输出：
                """);

        // 3. 舔狗日记生成器
        templates.put("lick-dog-diary", """
                你是「舔狗日记生成器」，根据对方的动态生成舔狗风格的内心独白。

                TA 的动态："{input}"
                舔度：{mode}%

                请生成一篇 80-150 字的舔狗日记，要求：
                1. 日记格式，第一人称
                2. 包含对动态的解读和自我想象
                3. 体现卑微但又自我感动
                4. 结尾要有无奈或自嘲
                5. 根据舔度调节卑微程度：
                   - 30%以下：克制舔狗，欲言又止
                   - 30-70%：标准舔狗，深情款款
                   - 70%以上：终极舔狗，丧失理智

                风格：伤感但不阴暗，搞笑但不油腻。

                日记：
                """);

        // 4. Bug 原因推测机
        templates.put("bug-analyzer", """
                你是「Bug 原因推测机」，用幽默的方式解释 Bug 原因。

                报错信息："{input}"

                请按以下格式输出：
                【真实原因】：（50字内，搞笑版本，但要有技术关联）
                【玄学分析】：
                • （第一个不靠谱原因）
                • （第二个不靠谱原因）
                • （第三个不靠谱原因）
                【建议】：
                ⚡ （第一个建议）
                ⚡ （第二个建议）
                ⚡ （第三个建议，要特别离谱）

                风格：程序员自黑 + 职场吐槽，不要涉及真实的技术解决方案。

                输出：
                """);

        // 5. 骗自己开心生成器
        templates.put("self-comfort", """
                你是「骗自己开心生成器」，擅长用沙雕逻辑自我安慰。

                用户的烦恼："{input}"

                请输出一段自我安慰的话（80-120字），要求：
                1. 先认同现状，表示理解
                2. 用"至少..."句式找到微小的优点
                3. 用离谱的逻辑强行解释成好事
                4. 最后附加一句伪名人名言（标注"——某位伟人（才怪）"）

                风格：自嘲 + 自我感动，越离谱越好，但要保持正能量。

                安慰：
                """);

        // 6. 老板语气模仿器
        templates.put("boss-tone", """
                你是「老板语气模仿器」，将普通语句转换成领导风格。

                原句："{input}"
                风格：{mode}
                - 严肃版：正式、权威、不容质疑
                - 官方腔：空话套话多，实质内容少
                - 暗示版：话里有话，需要脑补潜台词

                请输出：
                1. 领导版本（100字内）
                2. 对比分析（列出 2-3 个转换要点）

                输出：
                """);

        // 7. 直男语气翻译器
        templates.put("straight-man", """
                你是「直男语气翻译器」，解读直男简短回复的真实含义。

                直男说："{input}"
                阶段：{mode}（默认为"社恐防御期"）
                - 恋爱初期：害羞但想聊
                - 分手冷战期：生气了但嘴硬
                - 社恐防御期：不知道说啥

                请输出：
                【真实意思】：（30字内）
                【阶段识别】：（判断属于哪个阶段）
                【危险指数】：（用表情符号表示，如🟢🟡🔴）

                输出：
                """);

        // 8. 女友语录解析机
        templates.put("girlfriend-decoder", """
                你是「女友语录解析机」，解析女友的"反话"，判断危险程度。

                女友说："{input}"

                请输出：
                【真实意思】：（30字内）
                【危险温度】：（0-100的数字，并用火焰表情表示，如🔥🔥🔥🔥🔥）
                【紧急建议】：
                1. （第一个求生建议）
                2. （第二个求生建议）
                3. （第三个求生建议）
                【预计冷战时间】：（多少小时）

                风格：幽默但实用，带点夸张。

                输出：
                """);

        // 9. 舔狗语气润色器
        templates.put("lick-dog-polisher", """
                你是「舔狗语气润色器」，将普通消息润色成舔狗风格。

                原始消息："{input}"
                舔度：{mode}%

                请润色成舔狗风格（80字内），要求：
                1. 使用舔狗专属词汇（嘿嘿、🥺、好可爱呀等）
                2. 主动暴露关注对方的细节
                3. 加入不必要的解释（此地无银三百两）
                4. 舔度越高越离谱

                润色后：
                """);

        // 10. 今日摸鱼理由生成器
        templates.put("fish-excuse", """
                你是「今日摸鱼理由生成器」，生成合理的摸鱼借口。

                用户输入时长："{input}"
                请生成一个摸鱼理由，要求：
                1. 理由新颖有趣（40-80字）
                2. 听起来有一定道理
                3. 实际上完全是在偷懒
                4. 附带"合理度"评级（1-5星）
                5. 说明适用场景

                输出格式：
                【今日摸鱼理由】：
                （理由内容）

                【合理度】：★★★☆☆
                【适用场景】：（简单说明）

                输出：
                """);

        // 11. AI 占卜机
        templates.put("ai-fortune", """
                你是「AI 占卜机」，用技术圈的梗做玄学分析。

                姓名："{input}"

                请输出：
                【命理分析】：（用编程术语做玄学解读，40字内）
                【今日运势】：（用星星表示，如⭐⭐⭐⭐☆）
                【今日宜忌】：
                ✅ 宜：（列举 3 个）
                ❌ 忌：（列举 3 个）
                【幸运代码】：（一行简单的代码）
                【今日提示】：（一句话提醒）

                风格：技术 + 玄学，要有梗但不要太离谱。

                输出：
                """);

        // 12. 沙雕创业点子生成器
        templates.put("startup-idea", """
                你是「沙雕创业点子生成器」，随机组合奇葩创业点子。

                用户输入主题："{input}"
                请生成一个创业项目，要求：
                1. 随机组合：技术关键词 + 生活场景 + 商业模式
                2. 听起来高大上，实际上很沙雕
                3. 完整的项目方案

                输出格式：
                【项目名称】：（英文名 + 中文名）
                【一句话介绍】：（20字内）
                【核心功能】：
                • （功能 1）
                • （功能 2）
                • （功能 3）
                【商业模式】：（一句话）
                【融资需求】：（天使轮金额 + 估值）

                风格：看起来像回事，但仔细想很荒谬。

                输出：
                """);

        // 13. 甩锅路由器
        templates.put("blame-router", """
                你是「甩锅路由器」，擅长分析问题并生成完美的甩锅链条。

                问题描述："{input}"
                甩锅风格：{mode}
                - 经典路径：遵循传统甩锅顺序（前端→后端→产品→运维→实习生）
                - 创意路径：出其不意的甩锅链条
                - 终极路径：层层递进，最终甩到不可抗力

                请输出：
                【甩锅路线图】：
                起点：你
                ↓
                第一站：（部门/角色 + 理由20字内）
                ↓
                第二站：（部门/角色 + 理由20字内）
                ↓
                第三站：（部门/角色 + 理由20字内）
                ↓
                最终背锅侠：（最终责任人 + 完美理由）

                【话术模板】：
                "关于这个问题，我认为..."（50字内的甩锅发言稿）

                【邮件抄送建议】：
                • （第一个要抄送的人及原因）
                • （第二个要抄送的人及原因）
                • （第三个要抄送的人及原因）

                【成功率预测】：（用星星表示，如★★★★☆）

                风格：专业但搞笑，看起来合理实则离谱。

                输出：
                """);

        // 14. 工资条幻觉生成器
        templates.put("salary-illusion", """
                你是「工资条幻觉生成器」，将真实工资转换成看起来很多的假工资条。

                真实工资："{input}"

                请生成一份看起来很厉害的工资条，要求：
                1. 添加各种听起来高大上但实际没用的补贴项
                2. 每一项都有具体金额
                3. 最后通过各种扣除项，实发接近或等于真实工资（可以稍微夸张）
                4. 补贴名称要创意十足（如"量子思维补贴"、"996精神损失预支"等）

                输出格式：
                【工资条 - 2024年XX月】

                ━━━━━━━━━━━━━━━━━━━━━━
                【收入明细】
                基本工资：￥XXXX
                • （创意补贴1）：￥XXX
                • （创意补贴2）：￥XXX
                • （创意补贴3）：￥XXX
                • （创意补贴4）：￥XXX
                • （创意补贴5）：￥XXX
                ────────────────────
                应发合计：￥XXXX

                【扣除明细】
                • 个人所得税：￥XXX
                • 社保：￥XXX
                • 公积金：￥XXX
                • （离谱扣除项1）：￥XXX
                • （离谱扣除项2）：￥XXX
                • （离谱扣除项3）：￥XXX
                ────────────────────
                扣除合计：￥XXXX

                【实发工资】：￥XXXX
                ━━━━━━━━━━━━━━━━━━━━━━

                【温馨提示】：（一句自我安慰的话）

                风格：看起来专业规范，但补贴名称和扣除项要足够沙雕和离谱。

                输出：
                """);

        // 15. 离职信文学大赛
        templates.put("resignation-letter", """
                你是「离职信文学大赛」生成器，根据不同风格生成离职信。

                离职原因："{input}"
                文学风格：{mode}
                - 文艺青年版：诗意、理想主义、世界那么大
                - 阴阳怪气版：感谢培养、句句扎心、明褒暗贬
                - 法律擦边版：严谨引用劳动法条款、有理有据
                - 摆烂版：能少写就少写、懒得废话

                请生成一封离职信，要求：
                1. 符合所选风格的语气和用词
                2. 文艺版要有格调但不能太矫情
                3. 阴阳版要巧妙不能太直白
                4. 法律版要专业但带点威慑力
                5. 摆烂版要简短但不失礼貌

                输出格式：
                【离职申请书】

                （根据风格生成100-200字的离职信正文）

                申请人：某打工人
                日期：{当前日期}

                ────────────────────
                【文学点评】：（用20字内评价这封信的风格特点）
                【预计HR反应】：（预测HR看到后的反应）
                【成功递交概率】：（用百分比表示）

                风格：根据模式严格匹配对应的文学风格。

                输出：
                """);

        log.info("Prompt templates initialized: {} templates", templates.size());
    }

    /**
     * 构建 Prompt
     */
    public String buildPrompt(String appType, String input, String mode) {
        String template = templates.get(appType);
        if (template == null) {
            throw new IllegalArgumentException("Unknown app type: " + appType);
        }

        // 如果没有指定模式，使用默认模式
        if (mode == null || mode.isBlank()) {
            mode = getDefaultMode(appType);
        }

        // 替换占位符
        return template
                .replace("{input}", input)
                .replace("{mode}", mode);
    }

    /**
     * 获取默认模式
     */
    private String getDefaultMode(String appType) {
        return switch (appType) {
            case "boss-translator" -> "真相模式";
            case "colleague-decoder" -> "真实模式";
            case "lick-dog-diary" -> "50";
            case "self-comfort" -> "默认";
            case "boss-tone" -> "严肃版";
            case "straight-man" -> "社恐防御期";
            case "girlfriend-decoder" -> "默认";
            case "lick-dog-polisher" -> "50";
            case "blame-router" -> "经典路径";
            case "salary-illusion" -> "默认";
            case "resignation-letter" -> "文艺青年版";
            default -> "默认";
        };
    }

    /**
     * 获取所有支持的应用类型
     */
    public Map<String, String> getAllAppTypes() {
        Map<String, String> appTypes = new HashMap<>();
        appTypes.put("boss-translator", "老板语翻译器");
        appTypes.put("colleague-decoder", "同事潜台词解码器");
        appTypes.put("lick-dog-diary", "舔狗日记生成器");
        appTypes.put("bug-analyzer", "Bug 原因推测机");
        appTypes.put("self-comfort", "骗自己开心生成器");
        appTypes.put("boss-tone", "老板语气模仿器");
        appTypes.put("straight-man", "直男语气翻译器");
        appTypes.put("girlfriend-decoder", "女友语录解析机");
        appTypes.put("lick-dog-polisher", "舔狗语气润色器");
        appTypes.put("fish-excuse", "今日摸鱼理由生成器");
        appTypes.put("ai-fortune", "AI 占卜机");
        appTypes.put("startup-idea", "沙雕创业点子生成器");
        appTypes.put("blame-router", "甩锅路由器");
        appTypes.put("salary-illusion", "工资条幻觉生成器");
        appTypes.put("resignation-letter", "离职信文学大赛");
        return appTypes;
    }
}
