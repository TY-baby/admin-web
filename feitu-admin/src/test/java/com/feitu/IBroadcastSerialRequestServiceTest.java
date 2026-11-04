package com.feitu;

import com.feitu.broadcast.service.IBroadcastSerialRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;



@SpringBootTest(classes = FeiTuApplication.class)
public class IBroadcastSerialRequestServiceTest {
    @Autowired
    IBroadcastSerialRequestService iBroadcastSerialRequestService;

}
