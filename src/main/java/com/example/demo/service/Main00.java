package com.example.demo.service;

import java.util.Scanner;

public class Main00 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		    GameFlow.playGame(sc);
		}
	}
	

//		if(modeNyuryoku == 3) {
//			System.out.println("3回入力に失敗しました。");
//			System.out.println("店長：う～ん。体調悪いみたいだし今日はやめておこうか");
//			System.out.println("　　　=== お好み焼き焼きゲームを終了します ===　　");
//			return ;
//		}else if(modeNyuryoku == 1) {
//			CookInput.modeone();
//		}
//		
//		//モード選択後コメント
//		GameFlow.modeComment(modeNyuryoku);
//		
//		GameFlow.taishoIntro();
//		CookInput.waitEnter(sc,"準備ができたらEnterキーを押して注文を確認しましょう...");
//		
//		//注文生成、表示
//		int randam = GameFlow.createOrder();
//		GameFlow.showOrder(randam);
//		CookInput.waitEnter(sc,"確認できたらEnterキーを押して大将と一緒に準備を始めましょう");
//		
//		//火力選択
//		GameFlow.fireSelect();
//		int hi = sc.nextInt();
//		sc.nextLine();
//		CookInput.checkFirePower(hi);
		
	


