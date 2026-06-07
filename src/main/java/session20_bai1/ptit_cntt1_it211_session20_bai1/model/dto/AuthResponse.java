package session20_bai1.ptit_cntt1_it211_session20_bai1.model.dto;

import lombok.*;
import session20_bai1.ptit_cntt1_it211_session20_bai1.model.entity.Employee;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResponse {

    private String accessToken;

    private String refreshToken;

    private String registerUserName;

    private String registerFullName;
}