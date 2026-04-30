package com.example.demo.service;

import java.util.InputMismatchException;
import java.util.Scanner;

public class CookInput {
	
	//モード入力・判定
	public static int checkMode(Scanner sc) {
		int count = 0;
		int modeNyu = 0;
		
		while(count < 3) {
			try{
				System.out.println("1か2を入力し遊びたいモードを選択してください");
				modeNyu = sc.nextInt();
				sc.nextLine();
				//modeの箱を持ち上げて中を見る
				if(modeNyu == 1 || modeNyu == 2) {
					return modeNyu;
					
				}else {
					System.out.println("1と2以外の数字が入力されました");
					count++;
					if(count < 3) {
						System.out.println("再度入力してください。3回まで入力できます");
					}
				}
			}catch(InputMismatchException e){
				System.out.println("1と2以外のものが入力されました");
				//ここではまだmodeの箱の中にはabcなどのエラー品が入ったままなので
				//箱の中を一旦捨てるために
				sc.nextLine(); //　を行う。
				count++;
				if(count < 3) {
					System.out.println("再度入力してください。3回まで入力できます");
				}
			}
		}
		return -1;
	}
	
	//エンターキー待ち
	public static void waitEnter(Scanner sc,String message) {
		System.out.println(message);
		sc.nextLine();
	}
	
	public static void checkFirePower(int hi) {
		String[] karyokukome = {
				"ええな！弱火はな、焦らんでええのが強みやな。\n" + "　　　じっくり焼けばちゃんと美味しくなるで！",
				"おっ、中火やな！一番ええ火加減や。\n" + "　　　落ち着いてやればうまくいくで！",
				"おっと強火か！攻めるなあ！\n" + "　　　油断したらすぐ焦げるから、気ぃつけて焼いてくで！"};
		System.out.println("大将：" + karyokukome[(hi - 1)]);
		
	}
}

//[注文表示]
//Input.waitEnter(sc,"確認できたらEnterキー");
//
//[火力入力] (チャレンジモードのみ)
//firePower = checkFirePower(sc, mode);
//
//[ひっくり返し回数入力]
//flipCount = checkFlipCount(sc);
//
//[焼き時間入力] (flipCount分)
//flipTimes = checkFlipTimes(sc, flipCount);
//
//→ CookInputにまとめて返す
