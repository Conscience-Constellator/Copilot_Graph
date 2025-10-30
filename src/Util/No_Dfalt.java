package Util;

import CC.COd.Finishd;
import CC.COd.Alias;

import static Util.MultiplX.MultiplX;

public class No_Dfalt
{
	public static boolean Of_Dfalt(
		boolean Bool,
		boolean Dfalt)
	{
		return MultiplX(!Bool,
			Bool,
			Dfalt);
	}
		@Alias @Finishd(Is_Finishd=true)
		public static boolean No_Dfalt(
			boolean Bool,
			boolean Dfalt)
		{return Of_Dfalt(Bool,Dfalt);}
	public static char O_Dfalt(
		char ChR,
		char Dfalt)
	{
		return MultiplX(ChR==0,
			ChR,
			Dfalt);
	}
		@Alias @Finishd(Is_Finishd=true)
		public static char No_Dfalt(
			char ChR,
			char Dfalt)
		{return O_Dfalt(ChR,Dfalt);}
	public static float O_Dfalt(
		float Num,
		float Dfalt)
	{
		return MultiplX(Num==0,
			Num,
			Dfalt);
	}
		@Alias @Finishd(Is_Finishd=true)
		public static float No_Dfalt(
			float Num,
			float Dfalt)
		{return O_Dfalt(Num,Dfalt);}
	public static double O_Dfalt(
		double Num,
		double Dfalt)
	{
		return MultiplX(Num==0,
			Num,
			Dfalt);
	}
		@Alias @Finishd(Is_Finishd=true)
		public static double No_Dfalt(
			double Num,
			double Dfalt)
		{return O_Dfalt(Num,Dfalt);}
	public static byte O_Dfalt(
		byte Num,
		byte Dfalt)
	{
		return MultiplX(Num==0,
			Num,
			Dfalt);
	}
		@Alias @Finishd(Is_Finishd=true)
		public static byte No_Dfalt(
			byte Num,
			byte Dfalt)
		{return O_Dfalt(Num,Dfalt);}
	public static short O_Dfalt(
		short Num,
		short Dfalt)
	{
		return MultiplX(Num==0,
			Num,
			Dfalt);
	}
		@Alias @Finishd(Is_Finishd=true)
		public static short No_Dfalt(
			short Num,
			short Dfalt)
		{return O_Dfalt(Num,Dfalt);}
	public static int O_Dfalt(
		int Num,
		int Dfalt)
	{
		return MultiplX(Num==0,
			Num,
			Dfalt);
	}
		@Alias @Finishd(Is_Finishd=true)
		public static int No_Dfalt(
			int Num,
			int Dfalt)
		{return O_Dfalt(Num,Dfalt);}
	public static long O_Dfalt(
		long Num,
		long Dfalt)
	{
		return MultiplX(Num==0,
			Num,
			Dfalt);
	}
		@Alias @Finishd(Is_Finishd=true)
		public static long No_Dfalt(
			long Num,
			long Dfalt)
		{return O_Dfalt(Num,Dfalt);}
	@Finishd(Is_Finishd=true)
	public static <Typ>Typ Nul_Dfalt(
		Typ Point,
		Typ Dfalt)
	{
		return MultiplX(Point==null,
			Point,
			Dfalt);
	}
		@Alias @Finishd(Is_Finishd=true)
		public static <Typ>Typ No_Dfalt(
			Typ Point,
			Typ Dfalt)
		{return Nul_Dfalt(Point,Dfalt);}
}