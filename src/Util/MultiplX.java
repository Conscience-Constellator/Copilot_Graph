package Util;

import static CC.Encycloped.Abs.Org.Comput.Bi.Bool$$Num.Statc.*;

public abstract class MultiplX
{
	public static boolean MultiplX(boolean Swich,
		boolean A,
		boolean B)
	{
		return (Swich)?
			B:A;
	}
	public static boolean MultiplX(int Swich,
		boolean A,
		boolean B)
	{
		return MultiplX(Int$Bool(Swich),
			A,B);
	}
	public static boolean MultiplX(long Swich,
		boolean A,
		boolean B)
	{
		return MultiplX(Long$Bool(Swich),
			A,B);
	}
	public static char MultiplX(boolean Swich,
		char A,
		char B)
	{
		return (Swich)?
			B:A;
	}
	public static float MultiplX(boolean Swich,
		float A,
		float B)
	{
		return (Swich)?
			B:A;
	}
	public static double MultiplX(boolean Swich,
		double A,
		double B)
	{
		return (Swich)?
			B:A;
	}
	public static byte MultiplX(boolean Swich,
		byte A,
		byte B)
	{
		return (Swich)?
			B:A;
	}
	public static short MultiplX(boolean Swich,
		short A,
		short B)
	{
		return (Swich)?
			B:A;
	}
	public static int MultiplX(boolean Swich,
		int A,
		int B)
	{
		return (Swich)?
			B:A;
	}
	public static long MultiplX(boolean Swich,
		long A,
		long B)
	{
		return (Swich)?
			B:A;
	}
	/*Due to pointer bits being inaccessible in Java,
	 *bitwise can't be used.*/
	public static <Typ>Typ MultiplX(boolean Swich,
		Typ A,
		Typ B)
	{
		return (Swich)?
			B:A;
	}
	public static <Typ>Typ MultiplX(int Swich,
		Typ A,
		Typ B)
	{
		return MultiplX(Int$Bool(Swich),
			B,A);
	}
	public static <Typ>Typ MultiplX(long Swich,
		Typ A,
		Typ B)
	{
		return MultiplX(Long$Bool(Swich),
			B,A);
	}
}