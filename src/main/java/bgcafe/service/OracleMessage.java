package bgcafe.service;

import java.sql.SQLException;

// 저장 프로시저와 트리거가 낸 오류(ORA-20001 ~ ORA-20020)에서 화면에 보여 줄 문장을 꺼낸다.
public class OracleMessage {

    // 저장 프로시저나 트리거가 낸 오류가 아니면 null
    public static String find(Exception e) {
        Throwable cause = e;
        while (cause != null) {
            if (cause instanceof SQLException) {
                int code = ((SQLException) cause).getErrorCode();
                if (code >= 20001 && code <= 20020) {
                    // "ORA-20003: 보유 포인트(...)" 첫 줄에서 "ORA-20003: " 뒤의 문장
                    String line = cause.getMessage().split("\n")[0];
                    return line.substring(line.indexOf(":") + 1).trim();
                }
            }
            cause = cause.getCause();
        }
        return null;
    }
}
