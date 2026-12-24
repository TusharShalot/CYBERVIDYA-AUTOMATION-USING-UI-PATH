
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import java.net.URI;
import java.net.http.*;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.ConcurrentHashMap;
import com.google.gson.JsonObject;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.util.Arrays;

public class CyberVidya extends TelegramLongPollingBot {
    SendMessage response = new SendMessage();
    long chatId = Long.parseLong("8266848659");
    static ConcurrentHashMap<Integer, int[]> map = new ConcurrentHashMap<>();
    boolean firstrun = false;

    // Bot Credentials
    @Override
    public String getBotUsername() {
        return "Cyber_vidya_bot";
    }

    @Override
    public String getBotToken() {
        return "add_bot_token";
    }

    // Receive Messages
    @Override
    public void onUpdateReceived(Update update) {

        if (update.hasMessage() && update.getMessage().hasText()) {


            String message = update.getMessage().getText();

            System.out.println(chatId);

            String reply=" ";

            if (message.contains("/start")) {
                reply = "HELLO! IM CYBERVIDYA BOT I WILL HELP ME MANAGING YOUR ATTENDANCE " +
                        "(CREATED BY VANSH GARG )";
            } else if (message.contains("FULL ATTENDANCE")) {
                fullAttendance();
                return;
            }
            else if(message.contains("LEAVES"))
            {
                leaveCalculation();
                return;
            }
            else if(message.contains("TEST"))
            {
                testNotification();
                return;
            }


            else {
                reply = "SORRY THATS NOT AVAILABLE YET";
            }

            // Send Response
            response.setChatId(String.valueOf(chatId));
            response.setText(reply);

            try {
                execute(response);
            } catch (TelegramApiException e) {
                e.printStackTrace();
            }
        }
    }

    // Main Method
    public static void main(String[] args) {

        try {

            TelegramBotsApi botsApi =
                    new TelegramBotsApi(DefaultBotSession.class);

            botsApi.registerBot(new CyberVidya());
            map.put(1, new int[]{100, 100, 100});
            map.put(2, new int[]{100, 100, 100});
            map.put(3, new int[]{100, 100, 100});
            map.put(Integer.valueOf("4"), new int[]{100, 100, 100});
            map.put(Integer.valueOf("5"), new int[]{100, 100, 100});
            map.put(Integer.valueOf("6"), new int[]{100, 100, 100});
            map.put(Integer.valueOf("7"), new int[]{100, 100, 100});
            map.put(Integer.valueOf("8"), new int[]{100, 100, 100});



            System.out.println("Bot Started Successfully!");


            CyberVidya bot = new CyberVidya();
            bot.startApiRefresh();


        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    static String subjectName(int id)
    {
        if(id==1)
            return "ANALYSIS OF ALGORITHM";
        else if(id==2)
            return "ANALYSIS OF ALGORITHM LAB";
        else if(id==3)
            return "COMMUNICATION FOR EMP";
        else if (id==4)
            return "MACHINE LEARNING";
        else if(id==5)
            return "INTERSHIP";
        else if(id==6)
            return "MAJOR PROJECT";
        else if(id==7)
            return "ROBOTIC AUTOMATION";
        else
            return "WEB DEV 2";

    }
    void leaveCalculation() {

        StringBuilder mess = new StringBuilder();

        mess.append("📊 LEAVE CALCULATION REPORT\n");
        mess.append("Minimum Required Attendance: 75%\n\n");

        for (int id = 1; id <= 8; id++) {

            int[] data = map.get(id);

            if (data == null) {
                continue;
            }

            int present = data[0];
            int total = data[1];

            mess.append("📚 ").append(subjectName(id)).append("\n");

            if (total == 0) {
                mess.append("No lectures conducted yet.\n\n");
                continue;
            }

            // Maximum additional leaves while maintaining 75%
            int allowedLeaves = (4 * present - 3 * total) / 3;

            if (allowedLeaves >= 0) {

                mess.append("Leaves Available: ")
                        .append(allowedLeaves)
                        .append("\n");

            } else {

                // Consecutive lectures required to reach 75%
                int requiredClasses = 3 * total - 4 * present;

                mess.append("Leaves Available: 0\n");
                mess.append("Attend next ")
                        .append(requiredClasses)
                        .append(" consecutive lectures to reach 75%.\n");
            }

            mess.append("Current Attendance: ")
                    .append(data[2])
                    .append("%\n\n");
        }

        SendMessage msg = new SendMessage();
        msg.setChatId(String.valueOf(chatId));
        msg.setText(mess.toString());

        try {
            execute(msg);
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }

    void testNotification() {

        String mess = "🧪 CYBERVIDYA TEST NOTIFICATION\n\n"
                + "📚 Subject: Analysis of Algorithm\n"
                + "📌 Status: PRESENT\n"
                + "📊 Attendance: 35/40\n"
                + "📈 Percentage: 87%\n\n"
                + "✅ This is a dummy notification.";

        SendMessage response = new SendMessage();
        response.setChatId(String.valueOf(chatId));
        response.setText(mess);

        try {
            this.execute(response);
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }



    void startApiRefresh() {

        Thread t = new Thread(() -> {

            HttpClient client = HttpClient.newHttpClient();

            while (true) {

                try {

                    HttpRequest request = HttpRequest.newBuilder()
                            .uri(URI.create("http://localhost:3000/api/attendance"))
                            .GET()
                            .build();

                    HttpResponse<String> response = client.send(
                            request,
                            HttpResponse.BodyHandlers.ofString()
                    );

                    if (response.statusCode() == 200) {

                        JsonObject root = JsonParser
                                .parseString(response.body())
                                .getAsJsonObject();

                        JsonArray attendance = root.getAsJsonArray("attendance");

                        ConcurrentHashMap<Integer, int[]> newMap =
                                new ConcurrentHashMap<>();

                        for (JsonElement element : attendance) {

                            JsonObject obj = element.getAsJsonObject();

                            int id = Integer.parseInt(
                                    obj.get("S.No.").getAsString()
                            );

                            int present = Integer.parseInt(
                                    obj.get("Presents").getAsString()
                            );

                            int total = Integer.parseInt(
                                    obj.get("Lectures").getAsString()
                            );

                            String percentageText =
                                    obj.get("Attendance %").getAsString();

                            int percentage = Integer.parseInt(
                                    percentageText.replace("%", "")
                            );

                            newMap.put(id,
                                    new int[]{present, total, percentage});
                            if(firstrun&&map.get(id)[1]!=newMap.get(id)[1])
                            {
                                  String subject = subjectName(id);
                                  String att;
                                  if(map.get(id)[0]<newMap.get(id)[0])
                                  {
                                      //means attendance is increased
                                      att = "PRESENT";
                                  }
                                  else
                                  {
                                      att = "ABSENT";
                                  }
                                String mess = "🔔 ATTENDANCE UPDATE\n\n"
                                        + "📚 " + subject + "\n"
                                        + "📌 Status: " + att + "\n"
                                        + "📊 Attendance: " + newMap.get(id)[0]
                                        + "/" + newMap.get(id)[1] + "\n"
                                        + "📈 Percentage: " + newMap.get(id)[2] + "%";
                                  SendMessage response1 = new SendMessage();

                                response1.setChatId(String.valueOf(chatId));
                                response1.setText(mess);

                                try {
                                    this.execute(response1);
                                } catch (TelegramApiException e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                        firstrun= true;

                        map.clear();
                        map.putAll(newMap);
                        map.forEach((id, data) ->
                                System.out.println(id + " = " + Arrays.toString(data))
                        );

                    }

                    Thread.sleep(30000);

                } catch (Exception e) {

                    System.out.println("API Error: " + e.getMessage());

                    try {
                        Thread.sleep(30000);
                    } catch (InterruptedException ex) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }

            }

        });

        t.setDaemon(true);
        t.start();
    }
    void fullAttendance() {

        StringBuilder mess = new StringBuilder();

        mess.append("📚 FULL ATTENDANCE REPORT\n\n");

        for (int id = 1; id <= 8; id++) {

            int[] data = map.get(id);

            if (data == null) {
                continue;
            }

            String subject = subjectName(id);

            mess.append("Subject: ").append(subject).append("\n");
            mess.append("Present: ").append(data[0]).append("\n");
            mess.append("Total Lectures: ").append(data[1]).append("\n");
            mess.append("Attendance: ").append(data[2]).append("%\n");
            mess.append("----------------------\n");
        }

        SendMessage msg = new SendMessage();
        msg.setChatId(String.valueOf(chatId));
        msg.setText(mess.toString());

        try {
            execute(msg);
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }


}