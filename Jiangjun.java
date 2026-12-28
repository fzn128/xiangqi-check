import java.util.Scanner;
//中国象棋将军检测
public class Jiangjun
{
	//棋盘
	private String[][] arr = new String[10][9];//默认棋盘;
	
	// //单例模式
	// //1.私有属性
	// private static final Jiangjun jiangjun = new Jiangjun();
	// //2.私有无参构造方法
	// private Jiangjun(){}
	// //3.提供公共方法
	// public static Jiangjun getInstance(){
		// return jiangjun;
	// }
	
	//测试主方法
//	public static void main(String[] args){
//		//创建对象
//		Jiangjun jiangjun = new Jiangjun();
//		//jiangjun.baifangqizi();
//		jiangjun.ceshi();
//		jiangjun.bianli();
//		//System.out.println(jiangjun.hongjiangjunweizhi());
//		System.out.println("车是否将军红帅: " + jiangjun.hongshuaichejiangjun());
//		System.out.println("马是否将军红帅: " + jiangjun.hongshuaimajiangjun());
//		System.out.println("炮是否将军红帅: " + jiangjun.hongshuaipaojiangjun());
//		System.out.println("卒是否将军红帅: " + jiangjun.hongshuaizujiangjun());
//		System.out.println("=======================");
//		System.out.println("车是否将军黑将: " + jiangjun.heijiangchejiangjun());
//		System.out.println("马是否将军黑将: " + jiangjun.heijiangmajiangjun());
//		System.out.println("炮是否将军黑将: " + jiangjun.heijiangpaojiangjun());
//		System.out.println("兵是否将军黑将: " + jiangjun.heijiangbingjiangjun());
//	}
//	
	
	//遍历数组
	public void bianli(){
		System.out.println("==中国象棋(将军检测)==");
		System.out.println("  0 1 2 3 4 5 6 7 8");
		for(int i = 0; i < arr.length; i++){
			System.out.print(i + " ");
			for(int j = 0; j < arr[i].length; j++){
				if(arr[i][j] == null)arr[i][j] = ".";
				System.out.print(arr[i][j]+ " ");
			}
			System.out.println();
			//System.out.println(" " + i);
		}
		//System.out.println("   ０ １ ２ ３ ４ ５ ６ ７ ８");
	}
	
	//摆放棋子开始局面
	public void baifangqizi(){
		//红方棋子
		String[] hong = {"R","N","B","A","K","C","P"};
		//黑方棋子
		String[] hei = {"r","n","b","a","k","c","p"};

		//底线
		int youbian = 8;
		for(int i = 0; i <= 4; i++){
			//红底线
			arr[9][i] = hong[i];//左边
			arr[9][youbian] = hong[i];//右边

			//黑底线
			arr[0][i] = hei[i];//左边
			arr[0][youbian] = hei[i];//右边
			youbian--;
		}

		//兵卒
		for(int i = 0; i <= 8; i += 2){
			arr[6][i] = hong[6];//红兵
			arr[3][i] = hei[6];//黑卒
		}

		//红黑砲
		for(int i = 1; i <= 7; i += 6){
			arr[7][i] = hong[5];//红砲
			arr[2][i] = hei[5];//黑炮
		}
	}
	
	
	//测试
	public void ceshi(){
		arr[2][3] = "k";
		//arr[2][8] = "C";
		//arr[2][5] = "r";
		//arr[2][6] = "c";
		arr[1][3] = "P";
		//arr[7][5] = "R";
		//arr[7][6] = "N";
		//arr[7][8] = "c";
		//arr[5][4] = "n";
		//arr[9][4] = "n";
		//arr[8][4] = "n";
	}
	
	//将军在哪个坐标位置,如果在最低部一行返回true
//	public boolean hongjiangjunweizhi(){
//		String str1 = arr[9][3];
//		String str2 = arr[9][4];
//		String str3 = arr[9][5];
//		System.out.println(str1 + str2 + str3);
//		
//		//将军在最低部
//		if(str1.equals("K") || str2.equals("K") || str3.equals("K")){
//			return true;
//		}
//		return false;
//	}
//	
	//红帅被车将军检测
	private boolean hongshuaichejiangjun(){
//		//红帅不在最低部返回false
//		if(!hongjiangjunweizhi()){
//			return false;
//		}
//		
		//得到红帅的具体坐标
		int[] zuobiao = hongshuaizuobiao();
		
		//空值判断
		if(zuobiao.length == 0){
			return false;
		}
		
		//取出帅的坐标
		int x = zuobiao[0];
		int y = zuobiao[1];
		
		return chazhaochejiangjun(x,y);
//		//帅在不同位置分别处理
//		if(x == 9 && y == 3){
//			boolean bol = chazhaochejiangjun(x,y);
//			System.out.println("帅在9,3: " + bol);
//			return bol;
//		}else if(x == 9 && y == 4){
//			boolean bol = chazhaochejiangjun(x,y);
//			System.out.println("帅在9,4: " + bol);
//			return bol;
//		}else if(x == 9 && y == 5){
//			boolean bol = chazhaochejiangjun(x,y);
//			System.out.println("帅在9,5: " + bol);
//			return bol;
//		}
//		
	}
	
	//红帅在哪个坐标
	private int[] hongshuaizuobiao(){
		String str1 = arr[9][3];
		String str2 = arr[9][4];
		String str3 = arr[9][5];
		String str4 = arr[8][3];
		String str5 = arr[8][4];
		String str6 = arr[8][5];
		String str7 = arr[7][3];
		String str8 = arr[7][4];
		String str9 = arr[7][5];
		
		//检测红帅在最低部哪个坐标
		if(str1.equals("K")){
			return new int[]{9,3};
		}else if(str2.equals("K")){
			return new int[]{9,4};
		}else if(str3.equals("K")){
			return new int[]{9,5};
		}else if(str4.equals("K")){
			return new int[]{8,3};
		}else if(str5.equals("K")){
			return new int[]{8,4};
		}else if(str6.equals("K")){
			return new int[]{8,5};
		}else if(str7.equals("K")){
			return new int[]{7,3};
		}else if(str8.equals("K")){
			return new int[]{7,4};
		}else if(str9.equals("K")){
			return new int[]{7,5};
		}
		
		return new int[0];
	}
	
	//循环查找被车将军
	private boolean chazhaochejiangjun(int x , int y){
		//向右查找(y+1不包括自己,即跳过帅)
		for(int i = y + 1; i <= 8; i++){
			if(arr[x][i].equals("r")){
				return true;
			}else if(arr[x][i].equals(".")){
				continue;
			}else if(!arr[x][i].equals("r")){
				break;
			}
		}
		
		//向左查找(y-1不包括自己,即跳过帅)
		for(int i = y - 1; i >= 0; i--){
			if(arr[x][i].equals("r")){
				return true;
			}else if(arr[x][i].equals(".")){
				continue;
			}else if(!arr[x][i].equals("r")){
				break;
			}
		}
		
		//向下查找(x+1不包括自己,即跳过帅)
		for(int i = x + 1; i <= 9; i++){
			if(arr[i][y].equals("r")){
				return true;
			}else if(arr[i][y].equals(".")){
				continue;
			}else if(!arr[i][y].equals("r")){
				break;
			}
		}
		
		//向上查找(x-1不包括自己,即跳过帅)
		for(int i = x - 1; i >= 0; i--){
			if(arr[i][y].equals("r")){
				return true;
			}else if(arr[i][y].equals(".")){
				continue;
			}else if(!arr[i][y].equals("r")){
				break;
			}
		}
		
		return false;
	}
	
	//红帅被马将军检测
	private boolean hongshuaimajiangjun(){
		//查看红帅在哪个坐标位置
		int[] zuobiao = hongshuaizuobiao();
		
		//空值判断
		if(zuobiao.length == 0){
			return false;
		}
		
		//取出帅的坐标位置
		int x = zuobiao[0];
		int y = zuobiao[1];
		
		//如果红帅在最低一行
		if((x == 9 && y == 3) || (x == 9 && y == 4) || (x == 9 && y == 5)){
			return hongshuaidibumajiangjun(x,y);
		}
		
		//如果红帅在最低倒数第二行
		if((x == 8 && y == 3) || (x == 8 && y == 4) || (x == 8 && y == 5)){
			return hongshuaidibuermajiangjun(x,y);
		}
		
		//如果红帅在最低倒数第三行
		if((x == 7 && y == 3) || (x == 7 && y == 4) || (x == 7 && y == 5)){
			return hongshuaidibusanmajiangjun(x,y);
		}
		
		return false;
	}
	
	//红帅在最低部一行,被马将军
	private boolean hongshuaidibumajiangjun(int x , int y){
		//马位置,相对于当前红帅,红帅位置即是x和y坐标
		//位置1
		int max1 = x - 1;
		int may1 = y - 2; 
		//位置2
		int max2 = x - 2;
		int may2 = y - 1;
		//位置3
		int max3 = x - 2;
		int may3 = y + 1;
		//位置4
		int max4 = x - 1;
		int may4 = y + 2;
		
		//是否存在马
		String ma1 = arr[max1][may1];
		String ma2 = arr[max2][may2];
		String ma3 = arr[max3][may3];
		String ma4 = arr[max4][may4];
		
		//判断马存在就返回true
		if(ma1.equals("n")){
			//憋马腿
			String zi = arr[max1][may1 + 1];
			if(zi.equals(".")){
				return true;
			}
		}
		if(ma2.equals("n")){
			//憋马腿
			String zi = arr[max2 + 1][may2];
			if(zi.equals(".")){
				return true;
			}
		}
		if(ma3.equals("n")){
			//憋马腿
			String zi = arr[max3 + 1][may3];
			if(zi.equals(".")){
				return true;
			}
		}
		if(ma4.equals("n")){
			//憋马腿
			String zi = arr[max4][may4 - 1];
			if(zi.equals(".")){
				return true;
			}
		}
		return false;
	}
	
	//红帅在最低部倒数第二行,被马将军
	private boolean hongshuaidibuermajiangjun(int x, int y){
		//马位置,相对于当前红帅,红帅位置即是x和y坐标
		//位置1
		int max1 = x + 1;
		int may1 = y - 2;
		//位置2
		int max2 = x - 1;
		int may2 = y - 2;
		//位置3
		int max3 = x - 2;
		int may3 = y - 1;
		//位置4
		int max4 = x - 2;
		int may4 = y + 1;
		//位置5
		int max5 = x - 1;
		int may5 = y + 2;
		//位置6
		int max6 = x + 1;
		int may6 = y + 2;
		
		//是否存在马
		String ma1 = arr[max1][may1];
		String ma2 = arr[max2][may2];
		String ma3 = arr[max3][may3];
		String ma4 = arr[max4][may4];
		String ma5 = arr[max5][may5];
		String ma6 = arr[max6][may6];
		
		//判断马存在就返回true
		if(ma1.equals("n")){
			//憋马腿
			String zi = arr[max1][may1 + 1];
			if(zi.equals(".")){
				return true;
			}
		}
		if(ma2.equals("n")){
			//憋马腿
			String zi = arr[max2][may2 + 1];
			if(zi.equals(".")){
				return true;
			}
		}
		if(ma3.equals("n")){
			//憋马腿
			String zi = arr[max3 + 1][may3];
			if(zi.equals(".")){
				return true;
			}
		}
		if(ma4.equals("n")){
			//憋马腿
			String zi = arr[max4 + 1][may4];
			if(zi.equals(".")){
				return true;
			}
		}
		if(ma5.equals("n")){
			//憋马腿
			String zi = arr[max5][may5 - 1];
			if(zi.equals(".")){
				return true;
			}
		}
		if(ma6.equals("n")){
			//憋马腿
			String zi = arr[max6][may6 - 1];
			if(zi.equals(".")){
				return true;
			}
		}
		return false;
	}
	
	//红帅在最低部倒数第三行
	private boolean hongshuaidibusanmajiangjun(int x , int y){
		//马位置,相对于当前红帅,红帅位置即是x和y坐标
		//位置1
		int max1 = x + 2;
		int may1 = y - 1;
		//位置2
		int max2 = x + 1;
		int may2 = y - 2;
		//位置3
		int max3 = x - 1;
		int may3 = y - 2;
		//位置4
		int max4 = x - 2;
		int may4 = y - 1;
		//位置5
		int max5 = x - 2;
		int may5 = y + 1;
		//位置6
		int max6 = x - 1;
		int may6 = y + 2;
		//位置7
		int max7 = x + 1;
		int may7 = y + 2;
		//位置8
		int max8 = x + 2;
		int may8 = y + 1;
		
		//是否存在马
		String ma1 = arr[max1][may1];
		String ma2 = arr[max2][may2];
		String ma3 = arr[max3][may3];
		String ma4 = arr[max4][may4];
		String ma5 = arr[max5][may5];
		String ma6 = arr[max6][may6];
		String ma7 = arr[max7][may7];
		String ma8 = arr[max8][may8];
		
		//判断马存在就返回true
		if(ma1.equals("n")){
			//憋马腿
			String zi = arr[max1 - 1][may1];
			if(zi.equals(".")){
				return true;
			}
		}
		if(ma2.equals("n")){
			//憋马腿
			String zi = arr[max2][may2 + 1];
			if(zi.equals(".")){
				return true;
			}
		}
		if(ma3.equals("n")){
			//憋马腿
			String zi = arr[max3][may3 + 1];
			if(zi.equals(".")){
				return true;
			}
		}
		if(ma4.equals("n")){
			//憋马腿
			String zi = arr[max4 + 1][may4];
			if(zi.equals(".")){
				return true;
			}
		}
		if(ma5.equals("n")){
			//憋马腿
			String zi = arr[max5 + 1][may5];
			if(zi.equals(".")){
				return true;
			}
		}
		if(ma6.equals("n")){
			//憋马腿
			String zi = arr[max6][may6 - 1];
			if(zi.equals(".")){
				return true;
			}
		}
		if(ma7.equals("n")){
			//憋马腿
			String zi = arr[max7][may7 - 1];
			if(zi.equals(".")){
				return true;
			}
		}
		if(ma8.equals("n")){
			//憋马腿
			String zi = arr[max8 - 1][may8];
			if(zi.equals(".")){
				return true;
			}
		}
		
		return false;
	}
	
	//红帅被炮将军检测
	private boolean hongshuaipaojiangjun(){
		//查看红帅在哪个坐标位置
		int[] zuobiao = hongshuaizuobiao();

		//空值判断
		if(zuobiao.length == 0){
			return false;
		}

		//取出帅的坐标位置
		int x = zuobiao[0];
		int y = zuobiao[1];
		
		//红帅被炮将军检测
		return hongshuaipaojiangjunxy(x,y);
		
	}
	
	//红帅被炮将军
	private boolean hongshuaipaojiangjunxy(int x , int y){
		//向右查找是否被炮将军,y + 1不包括自己，即帅的位置,x和y即是红帅的坐标
		for(int i = y + 1; i <= 8; i++){
			if(arr[x][i].equals(".")){
				continue;
			}else{
				//System.out.println("隔子坐标: " + x + "," + i);
				if(gezihoupaoyou(x,i))return true;//从隔子坐标开始查找炮
				break;
			}
		}
		
		//向左查找
		for(int i = y - 1; i >= 0; i--){
			if(arr[x][i].equals(".")){
				continue;
			}else{
				if(gezihoupaozuo(x,i))return true;//从隔子坐标开始查找炮
				break;
			}
		}
		
		//向下查找
		for(int i = x + 1; i <= 9; i++){
			if(arr[i][y].equals(".")){
				continue;
			}else{
				if(gezihoupaoxia(i,y))return true;//从隔子坐标开始查找炮
				break;
			}
		}
		
		//向上查找
		for(int i = x - 1; i >= 0; i--){
			if(arr[i][y].equals(".")){
				continue;
			}else{
				if(gezihoupaoshang(i,y))return true;//从隔子坐标开始查找炮
				break;
			}
		}
		
		return false;
	}
	
	//从隔子坐标开始查找是否存在炮将军红帅(向右查找)
	private boolean gezihoupaoyou(int x, int y){
		//y+1,不包括自己
		for(int i = y + 1; i <= 8; i++){
			if(arr[x][i].equals("c")){
				return true;
			}else if(arr[x][i].equals(".")){
				continue;
			}else if(!arr[x][i].equals("c")){
				break;
			}
		}
		
		return false;
	}
	
	//从隔子坐标开始查找是否存在炮将军红帅(向左查找)
	private boolean gezihoupaozuo(int x, int y){
		//y-1,不包括自己
		for(int i = y - 1; i >= 0; i--){
			if(arr[x][i].equals("c")){
				return true;
			}else if(arr[x][i].equals(".")){
				continue;
			}else if(!arr[x][i].equals("c")){
				break;
			}
		}
		
		return false;
	}
	
	//从隔子坐标开始查找是否存在炮将军红帅(向下查找)
	private boolean gezihoupaoxia(int x , int y){
		for(int i = x + 1; i <= 9; i++){
			if(arr[i][y].equals("c")){
				return true;
			}else if(arr[i][y].equals(".")){
				continue;
			}else if(!arr[i][y].equals("c")){
				break;
			}
		}
		
		return false;
	}
	
	//从隔子坐标开始查找是否存在炮将军红帅(向上查找)
	private boolean gezihoupaoshang(int x , int y){
		for(int i = x - 1; i >= 0; i--){
			if(arr[i][y].equals("c")){
				return true;
			}else if(arr[i][y].equals(".")){
				continue;
			}else if(!arr[i][y].equals("c")){
				break;
			}
		}
		
		return false;
	}
	
	//红帅被卒将军检测
	private boolean hongshuaizujiangjun(){
		//查看红帅在哪个坐标位置
		int[] zuobiao = hongshuaizuobiao();

		//空值判断
		if(zuobiao.length == 0){
			return false;
		}

		//取出帅的坐标位置
		int x = zuobiao[0];
		int y = zuobiao[1];
		
		//卒将军检测
		if(hongshuaidizujiangjun(x,y))return true;
		
		//如果红帅在最低一行
//		if((x == 9 && y == 3) || (x == 9 && y == 4) || (x == 9 && y == 5)){
//			 if(hongshuaidizujiangjun(x,y))return true;
//		}
//
//		//如果红帅在最低倒数第二行
//		if((x == 8 && y == 3) || (x == 8 && y == 4) || (x == 8 && y == 5)){
//			if(hongshuaidizuerjiangjun(x,y))return true;
//		}
//
//		//如果红帅在最低倒数第三行
//		if((x == 7 && y == 3) || (x == 7 && y == 4) || (x == 7 && y == 5)){
//			if(hongshuaidizuerjiangjun(x,y))return true;
//		}
		
		return false;
	}
	
	//红帅在最低一行被卒将军
	private boolean hongshuaidizujiangjun(int x , int y){
		//x,y即是当前帅位置
		//卒位置1
		int zux1 = x;
		int zuy1 = y - 1;
		//卒位置2
		int zux2 = x - 1;
		int zuy2 = y;
		//卒位置3
		int zux3 = x;
		int zuy3 = y + 1;
		
		//是否存在卒
		String zu1 = arr[zux1][zuy1];
		String zu2 = arr[zux2][zuy2];
		String zu3 = arr[zux3][zuy3];
		
		//只要有一个存在就返回true
		if(zu1.equals("p") || zu2.equals("p") || zu3.equals("p")){
			return true;
		}
		
		return false;
	}
	
	//红帅在最低倒数第二行和第三行被卒将军
//	public boolean hongshuaidizuerjiangjun(int x , int y){
//		//x,y即是当前红帅
//		//卒位置1
//		int zux1 = x;
//		int zuy1 = y - 1;
//		//卒位置2
//		int zux2 = x;
//		int zuy2 = y + 1;
//		//卒位置3
//		int zux3 = x - 1;
//		int zuy3 = y;
//		//卒位置4
//		//int zux4 = x + 1;
//		//int zuy4 = y;
//		
//		//是否存在卒
//		String zu1 = arr[zux1][zuy1];
//		String zu2 = arr[zux2][zuy2];
//		String zu3 = arr[zux3][zuy3];
//		//String zu4 = arr[zux4][zuy4];
//		
//		//只要有一个卒存在就返回true
//		if(zu1.equals("p") || zu2.equals("p") || zu3.equals("p")){
//			return true;
//		}
//		
//		return false;
//	}
//	
	
	//---------------------------以下是黑将检测-----------------------------
	
	//查找黑将位置
	private int[] heijiangweizhi(){
		//将位置
		String zi1 = arr[0][3];
		String zi2 = arr[0][4];
		String zi3 = arr[0][5];
		String zi4 = arr[1][3];
		String zi5 = arr[1][4];
		String zi6 = arr[1][5];
		String zi7 = arr[2][3];
		String zi8 = arr[2][4];
		String zi9 = arr[2][5];
		
		//返回黑将位置坐标
		if(zi1.equals("k")){
			return new int[]{0,3};
		}else if(zi2.equals("k")){
			return new int[]{0,4};
		}else if(zi3.equals("k")){
			return new int[]{0,5};
		}else if(zi4.equals("k")){
			return new int[]{1,3};
		}else if(zi5.equals("k")){
			return new int[]{1,4};
		}else if(zi6.equals("k")){
			return new int[]{1,5};
		}else if(zi7.equals("k")){
			return new int[]{2,3};
		}else if(zi8.equals("k")){
			return new int[]{2,4};
		}else if(zi9.equals("k")){
			return new int[]{2,5};
		}
		
		return new int[0];
	}
	
	//黑将被车将军
	private boolean heijiangchejiangjun(){
		//查找将位置
		int[] zuobiao = heijiangweizhi();
		
		//空值判断
		if(zuobiao.length == 0)return false;
		
		//取出黑将坐标
		int x = zuobiao[0];
		int y = zuobiao[1];
		
		return heijiangbeichejiangjun(x,y);
	}
	
	//黑将被车将军检测
	private boolean heijiangbeichejiangjun(int x , int y){
		//x和y坐标即是黑将位置
		//向右查找是否存在车
		for(int i = y + 1; i <= 8; i++){
			if(arr[x][i].equals("R")){
				return true;
			}else if(arr[x][i].equals(".")){
				continue;
			}else if(!arr[x][i].equals("R")){
				break;
			}
		}

		//向左查找(y-1不包括自己,即跳过帅)
		for(int i = y - 1; i >= 0; i--){
			if(arr[x][i].equals("R")){
				return true;
			}else if(arr[x][i].equals(".")){
				continue;
			}else if(!arr[x][i].equals("R")){
				break;
			}
		}

		//向下查找(x+1不包括自己,即跳过帅)
		for(int i = x + 1; i <= 9; i++){
			if(arr[i][y].equals("R")){
				return true;
			}else if(arr[i][y].equals(".")){
				continue;
			}else if(!arr[i][y].equals("R")){
				break;
			}
		}

		//向上查找(x-1不包括自己,即跳过帅)
		for(int i = x - 1; i >= 0; i--){
			if(arr[i][y].equals("R")){
				return true;
			}else if(arr[i][y].equals(".")){
				continue;
			}else if(!arr[i][y].equals("R")){
				break;
			}
		}
		
		return false;
	}
	
	//黑将被马将军
	private boolean heijiangmajiangjun(){
		//查找黑将位置
		//查找将位置
		int[] zuobiao = heijiangweizhi();

		//空值判断
		if(zuobiao.length == 0)return false;

		//取出黑将坐标
		int x = zuobiao[0];
		int y = zuobiao[1];
		
		//如果黑将在第一行
		if((x == 0 && y == 3) || (x == 0 && y == 4) || (x == 0 && y == 5)){
			return heijiangyixingmajiangjun(x,y);
		}
		
		//如果黑将在第二行
		if((x == 1 && y == 3) || (x == 1 && y == 4) || (x == 1 && y == 5)){
			return heijiangerxingmajiangjun(x,y);
		}
		
		//如果黑将在第三行
		if((x == 2 && y == 3) || (x == 2 && y == 4) || (x == 2 && y == 5)){
			return heijiangsanxingmajiangjun(x,y);
		}
		
		return false;
	}
	
	//黑将在第一行被马将军
	private boolean heijiangyixingmajiangjun(int x , int y){
		//x和y即是黑将位置
		//位置1
		int max1 = x + 1;
		int may1 = y - 2;
		//位置2
		int max2 = x + 2;
		int may2 = y - 1;
		//位置3
		int max3 = x + 2;
		int may3 = y + 1;
		//位置4
		int max4 = x + 1;
		int may4 = y + 2;
		
		//是否存在马
		String ma1 = arr[max1][may1];
		String ma2 = arr[max2][may2];
		String ma3 = arr[max3][may3];
		String ma4 = arr[max4][may4];
		
		//存在马返回true
		if(ma1.equals("N")){
			//憋马腿
			String zi = arr[max1][may1 + 1];
			if(zi.equals(".")){
				return true;
			}
		}
		if(ma2.equals("N")){
			//憋马腿
			String zi = arr[max2 - 1][may2];
			if(zi.equals(".")){
				return true;
			}
		}
		if(ma3.equals("N")){
			//憋马腿
			String zi = arr[max3 - 1][may3];
			if(zi.equals(".")){
				return true;
			}
		}
		if(ma4.equals("N")){
			//憋马腿
			String zi = arr[max4][may4 - 1];
			if(zi.equals(".")){
				return true;
			}
		}
		
		return false;
	}
	
	//黑将在第二行被马将军
	private boolean heijiangerxingmajiangjun(int x , int y){
		//x和y即是黑将位置
		//位置1
		int max1 = x - 1;
		int may1 = y - 2;
		//位置2
		int max2 = x + 1;
		int may2 = y - 2;
		//位置3
		int max3 = x + 2;
		int may3 = y - 1;
		//位置4
		int max4 = x + 2;
		int may4 = y + 1;
		//位置5
		int max5 = x + 1;
		int may5 = y + 2;
		//位置6
		int max6 = x - 1;
		int may6 = y + 2;
		
		//是否存在马
		String ma1 = arr[max1][may1];
		String ma2 = arr[max2][may2];
		String ma3 = arr[max3][may3];
		String ma4 = arr[max4][may4];
		String ma5 = arr[max5][may5];
		String ma6 = arr[max6][may6];
		
		//存在马返回true
		if(ma1.equals("N")){
			//憋马腿
			String zi = arr[max1][may1 + 1];
			if(zi.equals(".")){
				return true;
			}
		}
		if(ma2.equals("N")){
			//憋马腿
			String zi = arr[max2][may2 + 1];
			if(zi.equals(".")){
				return true;
			}
		}
		if(ma3.equals("N")){
			//憋马腿
			String zi = arr[max3 - 1][may3];
			if(zi.equals(".")){
				return true;
			}
		}
		if(ma4.equals("N")){
			//憋马腿
			String zi = arr[max4 - 1][may4];
			if(zi.equals(".")){
				return true;
			}
		}
		if(ma5.equals("N")){
			//憋马腿
			String zi = arr[max5][may5 - 1];
			if(zi.equals(".")){
				return true;
			}
		}
		if(ma6.equals("N")){
			//憋马腿
			String zi = arr[max6][may6 - 1];
			if(zi.equals(".")){
				return true;
			}
		}
		
		return false;
	}
	
	//黑将在第三行被马将军
	private boolean heijiangsanxingmajiangjun(int x , int y){
		//x和y即是黑将位置
		//位置1
		int max1 = x - 2;
		int may1 = y - 1;
		//位置2
		int max2 = x - 1;
		int may2 = y - 2;
		//位置3
		int max3 = x + 1;
		int may3 = y - 2;
		//位置4
		int max4 = x + 2;
		int may4 = y - 1;
		//位置5
		int max5 = x + 2;
		int may5 = y + 1;
		//位置6
		int max6 = x + 1;
		int may6 = y + 2;
		//位置7
		int max7 = x - 1;
		int may7 = y + 2;
		//位置8
		int max8 = x - 2;
		int may8 = y + 1;
		
		//是否存在马
		String ma1 = arr[max1][may1];
		String ma2 = arr[max2][may2];
		String ma3 = arr[max3][may3];
		String ma4 = arr[max4][may4];
		String ma5 = arr[max5][may5];
		String ma6 = arr[max6][may6];
		String ma7 = arr[max7][may7];
		String ma8 = arr[max8][may8];
		
		//存在马返回true
		if(ma1.equals("N")){
			//憋马腿
			String zi = arr[max1 + 1][may1];
			if(zi.equals(".")){
				return true;
			}
		}
		if(ma2.equals("N")){
			//憋马腿
			String zi = arr[max2][may2 + 1];
			if(zi.equals(".")){
				return true;
			}
		}
		if(ma3.equals("N")){
			//憋马腿
			String zi = arr[max3][may3 + 1];
			if(zi.equals(".")){
				return true;
			}
		}
		if(ma4.equals("N")){
			//憋马腿
			String zi = arr[max4 - 1][may4];
			if(zi.equals(".")){
				return true;
			}
		}
		if(ma5.equals("N")){
			//憋马腿
			String zi = arr[max5 - 1][may5];
			if(zi.equals(".")){
				return true;
			}
		}
		if(ma6.equals("N")){
			//憋马腿
			String zi = arr[max6][may6 - 1];
			if(zi.equals(".")){
				return true;
			}
		}
		if(ma7.equals("N")){
			//憋马腿
			String zi = arr[max7][may7 - 1];
			if(zi.equals(".")){
				return true;
			}
		}
		if(ma8.equals("N")){
			//憋马腿
			String zi = arr[max8 + 1][may8];
			if(zi.equals(".")){
				return true;
			}
		}
		return false;
	}
	
	//黑将被炮将军
	private boolean heijiangpaojiangjun(){
		//查找黑将位置
		//查找将位置
		int[] zuobiao = heijiangweizhi();

		//空值判断
		if(zuobiao.length == 0)return false;

		//取出黑将坐标
		int x = zuobiao[0];
		int y = zuobiao[1];
		
		return heijiangpaojiangjunxy(x,y);
		
	}
	
	//黑将被炮将军
	private boolean heijiangpaojiangjunxy(int x , int y){
		//向右查找是否被炮将军,y + 1不包括自己，即将的位置,x和y即是黑将的坐标
		for(int i = y + 1; i <= 8; i++){
			if(arr[x][i].equals(".")){
				continue;
			}else{
				//System.out.println("隔子坐标: " + x + "," + i);
				if(heigezihoupaoyou(x,i))return true;//从隔子坐标开始查找炮
				break;
			}
		}

		//向左查找
		for(int i = y - 1; i >= 0; i--){
			if(arr[x][i].equals(".")){
				continue;
			}else{
				if(heigezihoupaozuo(x,i))return true;//从隔子坐标开始查找炮
				break;
			}
		}

		//向下查找
		for(int i = x + 1; i <= 9; i++){
			if(arr[i][y].equals(".")){
				continue;
			}else{
				if(heigezihoupaoxia(i,y))return true;//从隔子坐标开始查找炮
				break;
			}
		}

		//向上查找
		for(int i = x - 1; i >= 0; i--){
			if(arr[i][y].equals(".")){
				continue;
			}else{
				if(heigezihoupaoshang(i,y))return true;//从隔子坐标开始查找炮
				break;
			}
		}

		return false;
	}
	
	//从隔子坐标开始查找是否存在炮将军红帅(向右查找)
	private boolean heigezihoupaoyou(int x, int y){
		//y+1,不包括自己
		for(int i = y + 1; i <= 8; i++){
			if(arr[x][i].equals("C")){
				return true;
			}else if(arr[x][i].equals(".")){
				continue;
			}else if(!arr[x][i].equals("C")){
				break;
			}
		}

		return false;
	}

	//从隔子坐标开始查找是否存在炮将军红帅(向左查找)
	private boolean heigezihoupaozuo(int x, int y){
		//y-1,不包括自己
		for(int i = y - 1; i >= 0; i--){
			if(arr[x][i].equals("C")){
				return true;
			}else if(arr[x][i].equals(".")){
				continue;
			}else if(!arr[x][i].equals("C")){
				break;
			}
		}

		return false;
	}

	//从隔子坐标开始查找是否存在炮将军红帅(向下查找)
	private boolean heigezihoupaoxia(int x , int y){
		for(int i = x + 1; i <= 9; i++){
			if(arr[i][y].equals("C")){
				return true;
			}else if(arr[i][y].equals(".")){
				continue;
			}else if(!arr[i][y].equals("C")){
				break;
			}
		}

		return false;
	}

	//从隔子坐标开始查找是否存在炮将军红帅(向上查找)
	private boolean heigezihoupaoshang(int x , int y){
		for(int i = x - 1; i >= 0; i--){
			if(arr[i][y].equals("C")){
				return true;
			}else if(arr[i][y].equals(".")){
				continue;
			}else if(!arr[i][y].equals("C")){
				break;
			}
		}

		return false;
	}
	
	//黑将被兵将军
	private boolean heijiangbingjiangjun(){
		//查找黑将位置
		//查找将位置
		int[] zuobiao = heijiangweizhi();

		//空值判断
		if(zuobiao.length == 0)return false;

		//取出黑将坐标
		int x = zuobiao[0];
		int y = zuobiao[1];
		
		//被兵将军检测
		return heijiangbeibingjiangjun(x,y);
		
	}
	
	//黑将被兵将军检测
	private boolean heijiangbeibingjiangjun(int x , int y){
		//x,y即是当前将位置
		//位置1
		int bingx1 = x;
		int bingy1 = y - 1;
		//位置2
		int bingx2 = x + 1;
		int bingy2 = y;
		//位置3
		int bingx3 = x;
		int bingy3 = y + 1;
		
		//是否存在兵
		String bing1 = arr[bingx1][bingy1];
		String bing2 = arr[bingx2][bingy2];
		String bing3 = arr[bingx3][bingy3];
		
		//只要有一个存在就返回true
		if(bing1.equals("P") || bing2.equals("P") || bing3.equals("P")){
			return true;
		}
		
		return false;
	}
	
	//返回是否将军
	public boolean jumianjiangjun(String fen){
		//接收界面传来的fen
		jiemianfen(fen);
		
		//将军判断
		if(hongshuaichejiangjun())return true;
		if(hongshuaimajiangjun())return true;
		if(hongshuaipaojiangjun())return true;
		if(hongshuaizujiangjun())return true;
		
		if(heijiangchejiangjun())return true;
		if(heijiangmajiangjun())return true;
		if(heijiangpaojiangjun())return true;
		if(heijiangbingjiangjun())return true;
		
		return false;
	}
	
	//接收界面传来的fen
	public void jiemianfen(String fen){
		//导入fen
		yasuodaoru(fen);
		
		//整理棋盘,将1转成.
		zhengliqipan();
	}
	
	//整理导入fen棋盘,将1转换.
	public void zhengliqipan(){
		for(int i = 0; i < arr.length; i++){
			for(int j = 0; j < arr[i].length; j++){
				if(arr[i][j].equals("1")){
					arr[i][j] = ".";
				}
			}
		}
	}
	
	//fen导入到棋盘(支持解压和压缩的格式)
	public void yasuodaoru(String zifuchuan){
		//调用解压方法进行解压
		String jieyahou = jieya(zifuchuan);
		//System.out.println("解压后fen: " + jieyahou);

		//调用写入棋盘方法
		fendaoru(jieyahou);

	}
	
	//解压fen字符串
	public String jieya(String zifuchuan){
		//new StringBuffer();//多线程安全,性能差

		//创建字符串拼接容器
		StringBuilder sb = new StringBuilder();//单线程使用,性能好
		//System.out.println("原字符串: " + zifuchuan);

		//读取字符串
		for(int i = 0; i < zifuchuan.length(); i++){
			if(zifuchuan.charAt(i) == '1'){
				sb.append("1");
			}else if(zifuchuan.charAt(i) == '2'){
				//方案1:手动增加
				//sb.append("1");
				//sb.append("1");

				//方案2://使用循环代替手动增加
				xunhuanzengjia(sb,zifuchuan.charAt(i));
			}else if(zifuchuan.charAt(i) == '3'){
				//sb.append("1");
				//sb.append("1");
				//sb.append("1");
				xunhuanzengjia(sb,zifuchuan.charAt(i));
			}else if(zifuchuan.charAt(i) == '4'){
				//sb.append("1");
				//sb.append("1");
				//sb.append("1");
				//sb.append("1");
				xunhuanzengjia(sb,zifuchuan.charAt(i));
			}else if(zifuchuan.charAt(i) == '5'){
				//sb.append("1");
				//sb.append("1");
				//sb.append("1");
				//sb.append("1");
				//sb.append("1");
				xunhuanzengjia(sb,zifuchuan.charAt(i));
			}else if(zifuchuan.charAt(i) == '6'){
				//sb.append("1");
				//sb.append("1");
				//sb.append("1");
				//sb.append("1");
				//sb.append("1");
				//sb.append("1");
				xunhuanzengjia(sb,zifuchuan.charAt(i));
			}else if(zifuchuan.charAt(i) == '7'){
				//sb.append("1");
				//sb.append("1");
				//sb.append("1");
				//sb.append("1");
				//sb.append("1");
				//sb.append("1");
				//sb.append("1");
				xunhuanzengjia(sb,zifuchuan.charAt(i));
			}else if(zifuchuan.charAt(i) == '8'){
				//sb.append("1");
				//sb.append("1");
				//sb.append("1");
				//sb.append("1");
				//sb.append("1");
				//sb.append("1");
				//sb.append("1");
				//sb.append("1");
				xunhuanzengjia(sb,zifuchuan.charAt(i));
			}else if(zifuchuan.charAt(i) == '9'){
				//sb.append("1");
				//sb.append("1");
				//sb.append("1");
				//sb.append("1");
				//sb.append("1");
				//sb.append("1");
				//sb.append("1");
				//sb.append("1");
				//sb.append("1");
				xunhuanzengjia(sb,zifuchuan.charAt(i));
			}else{
				sb.append(zifuchuan.charAt(i));
			} 
		}

		//System.out.println("新字符串: " + sb);

		return sb.toString();//将StringBuilder转换String字符串并返回
	}

	//循环增加
	private StringBuilder xunhuanzengjia(StringBuilder sb, char c){

		//将字符转换数字
		int jige = c - '0';
		//System.out.println("数字: " + jige);

		//循环增加
		for(int i = 0; i < jige; i++){
			sb.append("1");
		}

		return sb;
	}


	//优化后
	//导入fen到棋盘(fen需要解压)例子:11111aR1C/111k1C111/11c111n11/p11P1111p/11b111111/111111P11/P111P111P/111AB1111/111111111/cr1AK1B11 b - - 0 1
	private void fendaoru(String zifuchuan){
		//优化后,调用10次函数
//		xierushuzu(zifuchuan,0,-1,8);
//		xierushuzu(zifuchuan,1,9,18);
//		xierushuzu(zifuchuan,2,19,28);
//		xierushuzu(zifuchuan,3,29,38);
//		xierushuzu(zifuchuan,4,39,48);
//		xierushuzu(zifuchuan,5,49,58);
//		xierushuzu(zifuchuan,6,59,68);
//		xierushuzu(zifuchuan,7,69,78);
//		xierushuzu(zifuchuan,8,79,88);
//		xierushuzu(zifuchuan,9,89,98);

		//进一步优化,循环调用10次函数
		for(int i = 0, j = -1, k = 8; i <= 9 && j <= 89 && k <= 98;){
			xierushuzu(zifuchuan,i,j,k);
			i++;
			j += 10;
			k += 10;
		}

	}
	
	//导入fen到棋盘
	private void xierushuzu(String zifuchuan, int shuzuheng, int min, int max){
		//列数
		int lie = 0;

		for(int i = 0; i < zifuchuan.length(); i++){
			if(i > min && i <= max){
				arr[shuzuheng][lie++] = String.valueOf(zifuchuan.charAt(i));
			}
		}
	}
	
    // 使用或调试
    public static void main(String[] args) {
        // Jiangjun jiang = new Jiangjun();
        // boolean bool = jiang.jumianjiangjun("R3kab2/2Cna4/4bc3/4p3p/1C3n3/4c4/2P5P/N3B1Nr1/4A4/2BAK4 b - - 0 1");
        // if (bool) {
            // System.out.println("有棋子被将军");
        // } else {
            // System.out.println("未被将军");
        // }
        
        Jiangjun jiang = new Jiangjun();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("请输入fen字符串局面: ");
            String str = sc.next();
            
            boolean bool = jiang.jumianjiangjun(str);
            if (bool) {
                System.out.println("有棋子被将军");
                break;
            } else {
                System.out.println("未被将军");
                break;
            }
        }
    
    }
	
}
