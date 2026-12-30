package cn.bugstack.trigger.http;

import cn.bugstack.domain.activity.adapter.repository.IActivityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping("/api/test/crowd")
public class CrowdTestController {

    @Resource
    protected IActivityRepository repository;

    /**
     * 测试：验证用户是否在指定的标签人群中
     * 请求示例: GET /api/test/crowd/check?tagId=vip_users&userId=10086
     */
    @GetMapping("/check")
    public ResponseEntity<String> checkUserTag(
            @RequestParam("tagId") String tagId,
            @RequestParam("userId") String userId) {

        long startTime = System.currentTimeMillis();

        // 调用你的核心 BitMap 判断逻辑
        boolean isWithin = repository.isTagCrowdRange(tagId, userId);

        long costTime = System.currentTimeMillis() - startTime;

        // 组装返回结果，顺便把耗时打印出来，方便你在本地直观看到极致的性能
        String message = String.format(
                "验证结果: %s | tagId: %s | userId: %s | 接口耗时: %d ms",
                isWithin ? "命中 (True)" : "未命中 (False)",
                tagId,
                userId,
                costTime
        );

        return ResponseEntity.ok(message);
    }
}