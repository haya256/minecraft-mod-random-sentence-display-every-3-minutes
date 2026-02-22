package com.example.randomsentence;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RandomSentenceMod implements ClientModInitializer {

    public static final String MOD_ID = "randomsentence";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    // 3分 = 20tick/秒 × 60秒 × 3分
    private static final int INTERVAL_TICKS = 20 * 60 * 3;

    // 設定ファイルのパス (Minecraftフォルダ内の config/random-sentence.txt)
    private static final Path CONFIG_FILE = Path.of("config/random-sentence.txt");

    private int tickCount = 0;
    private final Random random = new Random();
    private List<String> sentences = new ArrayList<>();

    @Override
    public void onInitializeClient() {
        loadSentences();

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            // プレイヤーがワールドにいる間だけカウント
            if (client.player == null) return;

            tickCount++;
            if (tickCount >= INTERVAL_TICKS) {
                tickCount = 0;
                displayRandomSentence(client);
            }
        });

        LOGGER.info("Random Sentence Display MOD が起動しました。{}件の文章を読み込みました。", sentences.size());
    }

    private void loadSentences() {
        // 設定ファイルが存在しない場合はデフォルトを作成
        if (!Files.exists(CONFIG_FILE)) {
            createDefaultConfig();
        }

        try {
            sentences = Files.readAllLines(CONFIG_FILE, StandardCharsets.UTF_8)
                    .stream()
                    .filter(line -> !line.isBlank() && !line.startsWith("#"))
                    .toList();
            LOGGER.info("設定ファイルを読み込みました: {}", CONFIG_FILE.toAbsolutePath());
        } catch (IOException e) {
            LOGGER.error("設定ファイルの読み込みに失敗しました: {}", e.getMessage());
            sentences = List.of("設定ファイルを読み込めませんでした: " + CONFIG_FILE);
        }
    }

    private void createDefaultConfig() {
        try {
            Files.createDirectories(CONFIG_FILE.getParent());
            List<String> defaults = List.of(
                    "# random-sentence.txt",
                    "# 1行につき1つの文章を書いてください。",
                    "# '#' で始まる行はコメントとして無視されます。",
                    "#",
                    "今日も一日頑張りましょう！",
                    "水分補給を忘れずに！",
                    "休憩も大切ですよ。",
                    "背筋を伸ばしてみましょう！",
                    "良い探検を！",
                    "ダイヤを掘り当てろ！",
                    "夜はベッドで安全に過ごしましょう。"
            );
            Files.write(CONFIG_FILE, defaults, StandardCharsets.UTF_8);
            LOGGER.info("デフォルトの設定ファイルを作成しました: {}", CONFIG_FILE.toAbsolutePath());
        } catch (IOException e) {
            LOGGER.error("設定ファイルの作成に失敗しました: {}", e.getMessage());
        }
    }

    private void displayRandomSentence(MinecraftClient client) {
        if (sentences.isEmpty()) {
            LOGGER.warn("表示する文章がありません。設定ファイルを確認してください: {}", CONFIG_FILE);
            return;
        }

        String sentence = sentences.get(random.nextInt(sentences.size()));
        // false = チャット欄に表示 (true だとアクションバー)
        client.player.sendMessage(Text.literal(sentence), false);
    }
}
