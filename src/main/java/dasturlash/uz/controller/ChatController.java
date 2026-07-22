package dasturlash.uz.controller;

import dasturlash.uz.dto.MessageDTO;
import dasturlash.uz.util.SpringSecurityUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.security.Principal;

@Controller
@RequiredArgsConstructor
public class ChatController {

    private final SimpMessagingTemplate messagingTemplate;

    @MessageMapping("/chat/sendToAll")
    public void sendToAll(MessageDTO message, Principal principal) {
        // Principal — JwtChannelInterceptor tomonidan o'rnatilgan
        message.setFrom(principal.getName());
        messagingTemplate.convertAndSend("/topic/chat/messages", message);
    }

    @MessageMapping("/chat/sendToUser")
    public void sendToUser(MessageDTO message) {
        String username = SpringSecurityUtil.getCurrentProfile().getUsername();
        message.setFrom(username); // xavfsizlik: clientdan emas, tokendan
        messagingTemplate.convertAndSendToUser(
                message.getTo(),
                "/queue/chat/private/messages",
                message
        );
    }
}