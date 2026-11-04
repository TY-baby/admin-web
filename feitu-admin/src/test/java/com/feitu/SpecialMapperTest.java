package com.feitu;

//import com.feitu.law.mapper.LawRoomSpecialMapper;
import com.feitu.law.domain.LawRoomSpecial;
import com.feitu.law.domain.LawSpecial;
import com.feitu.law.service.impl.LawRoomSpecialServiceImpl;
import com.feitu.law.service.impl.LawSpecialServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest(classes = FeiTuApplication.class)
@Slf4j
public class SpecialMapperTest {
    @Autowired
    private LawSpecialServiceImpl broadcastSpecialService;
    @Autowired
    private LawRoomSpecialServiceImpl broadcastRoomSpecialService;

    @Test
    void transfer() {
        List<LawSpecial> list = broadcastSpecialService.selectBroadcastSpecialList(null);

        System.out.println(list);
        List<LawRoomSpecial> lawRoomSpecials = broadcastRoomSpecialService.selectBroadcastRoomSpecialList(null);
        System.out.println(lawRoomSpecials);
    }

}
