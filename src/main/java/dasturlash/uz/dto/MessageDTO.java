package dasturlash.uz.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MessageDTO {
    /** Username of the sender — set on the server from the token, never trusted from the client. */
    private String from;
    /** Username of the recipient (used for private messages). */
    private String to;
    /** Message body. */
    private String content;
}
