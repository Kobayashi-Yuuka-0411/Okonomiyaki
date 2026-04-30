package com.example.demo.service;

import java.util.Random;
import java.util.Scanner;

public class GameFlow {
	
	//ゲーム進行を行う
	public static void playGame(Scanner sc) {
		int modeNyuryoku = startGame(sc);
		
		
		
	}
	
	//入力チェックメソッド
	public static boolean checkContinue(int value) {
	    if (value == -1) {
	        System.out.println("3回入力に失敗しました。");
	        System.out.println("店長：今日はここまでにしておこうか…");
	        System.out.println("　　　=== お好み焼き焼きゲームを終了します ===　　");
	        return false;
	    }
	    return true;
	}
	
	//0 導入文
	public static void showIntro() {
		System.out.println("　　　=== お好み焼き焼きゲーム ===　　");
		System.out.println("");
		System.out.println("あなたは今日から関西風お好み焼き店の新人です。");
		System.out.println("まずは店長に出すお好み焼きを 3枚 焼いてみましょう。");
		System.out.println("隣では大阪で修行した大将が焼き方を教えてくれます。");
		System.out.println("ベストな焼き加減を目指しましょう。");
		System.out.println("");	
	}
	
	//ゲーム開始（モード選択まで）
	public static int startGame(Scanner sc) {
		showIntro();
		System.out.println("店長：もうすぐ大将が来ると思うんだけど、忘れてしまったから");
		System.out.println("　　　練習の前に1つ確認させてね。あなたはお好み焼き検定の");
		System.out.println("　　　資格って持っているんだっけ？持ってないんだっけ？");
		System.out.println("");
		System.out.println(" ------------------------------------------------ ");
		System.out.println();
		System.out.println("【モード選択】");
		System.out.println("　　　1.　持っている　　(知識を活かす：修行モード)　　　　　　　");
		System.out.println("　　　2.　持っていない　(気楽に焼く　：ゲームモード)　　　　");
		System.out.println("");
		System.out.println("※途中で遊ぶモードを切り替えることはできません");
		System.out.println("");
		
		int modeNyuryoku = CookInput.checkMode(sc);
		 checkContinue(modeNyuryoku);
		return modeNyuryoku;
	}
	
	
	//大将との出会い
	public static void taishoIntro() {
		System.out.println("大将：おっ！きみが店長が言うてた新人さんやな！よろしく！");
		System.out.println("　　　自分のことは「大将」って気軽に呼んでな！");
		System.out.println("　　　お好み焼きは焼きが重要なんや。\n　　　落ち着いて焦らんと一緒に焼いてこな！");
		System.out.println();
	}
	
	//注文が入る
	public static int createOrder() {
		Random rand = new Random();
		int randam = rand.nextInt(8);
		return randam;
	}
	
	public static void showOrder(int randam) {
		String[] order = {"豚玉","いか玉","ミックス","もちチーズ","明太マヨ","えび玉","コーン玉","キムチ玉"};
		System.out.println("　　　　　　🍳　注文が入りました！　🍳　　　");
		System.out.printf("%-50s"," ------------------------------------------------");
		System.out.println();
		System.out.printf("%-50s","|                                                |");
		System.out.println();
		System.out.printf("%-50s","|                注文:" + order[randam]/* + "      |"*/);
		System.out.println();
		System.out.printf("%-50s","|                                                |");
		System.out.println();
		System.out.printf("%-50s"," ------------------------------------------------");
		System.out.println();
	}
	
	public static void fireSelect() {
		System.out.println("火力を選んでください\n 1.弱火 \n 2.中火 \n 3.強火");
	}
}
