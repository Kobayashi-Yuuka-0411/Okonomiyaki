package com.example.demo.service;

public class Comennt {
	
	
		
	// モード別コメント（※移動も可）
	//モード選択後の店長コメント
	public static void modeComment(int modeNyuryoku) {
		System.out.println(" ------------------------------------------------ ");
		System.out.println("");
		String[] modeWord = {
				"　　　そうだそうだ、持ってたよね。数日前会った時に\n" + "　　　教えてもらったことを今思い出したよ。心強いなぁ！",
				"　　　あ、そうだったよね、ごめん別の方と混同しちゃってたみたい。\n" + "　　　大将は声が大きい人だけど元気なだけだから安心してね！"
		};
		System.out.println("店長：教えてくれてありがとう。\n" + modeWord[(modeNyuryoku-1)] );
		System.out.println("　　　よし、じゃあそろそろ厨房に行こうか。");
		System.out.println();
		System.out.println("* -- * -- * -- * -- * -- * -- * -- * -- * -- * -- *");
		System.out.println();
	}
	
	// 火力コメント
//	public static void firePowerComment(int) {
//		
//	}
//	
//	// 焼き中アドバイス（今後）
//	public static void taishoAdvice(int) {
//		
//	}
//	
//	// 焼き結果コメント（今後）
//	public static void resultComment(int){
//		
//	}
//	
//	// ランダムイベント（今後）
//	public static void eventComment(int) {
//		
//	}
//	
//	// エンディング（今後）
//	public static void endingComment(int){
//		
//			}
	
		
	}
