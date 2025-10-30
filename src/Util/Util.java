package Util;

/*Ubiq*/
import CC.COd.Finishd;

import static CC.Encycloped.Abs.Org.Syc.TXt.ContXt.ScAp;
import static CC.Encycloped.Abs.Org.Syc.TXt.ContXt.UnScAp;
import static CC.Encycloped.Abs.Org.Syc.TXt.Scan.ScAp_Braket;
import static CC.Encycloped.Abs.Org.Syc.TXt.TXt.*;
import java.util.List;

import static java.lang.Class.forName;
import static java.lang.Math.min;

public class Util
{
	//<editor-fold desc="Ovrlap">
	public static String Split_Dlimitr="\"";
	public static String ROp(String Prefx,
					String A,String B,
							 String	 Sufx)
	{
		return Prefx+
			   '{'+A+Split_Dlimitr+B+'}'+
				Sufx;
	}
	public static String ROp(
					String A,String B,
							 String	 Sufx)
	{
		return	'{'+A+Split_Dlimitr+B+'}'+
				Sufx;
	}
	/**
	 * Compress two strings by factoring out their common prefix or suffix.
	 * If both ways yield the same length, picks the suffix version.
	 *
	 * Examples:
	 *   compress("AABBB","AACBBB") → "{AAB"AAC}"BBB""
	 *   compress("CC.$.1$1.Bool$","CC.$.1$1.$Bool")
	 *      →""CC.$.1$1."{Bool$"$Bool}"
	 */
	public static String ComprS_Ovrlap(String A,String B)
	{
		int n=min(A.length(),
				  B.length());

		//1: longest common prefix
		int Prefx_IndX=0;
		while(Prefx_IndX<n&&A.charAt(Prefx_IndX)==
				   B.charAt(Prefx_IndX))
		{	Prefx_IndX+=1;	 }
		//2: longest common suffix (but don’t let it overlap the prefix!)
		  int Sufx_IndX=0;
		while(Sufx_IndX<n-Prefx_IndX&&
			A.charAt(A.length()-1-Sufx_IndX)==
			B.charAt(B.length()-1-Sufx_IndX))
		{	Sufx_IndX+=1;	}

		//the three parts for A
		String Prefx=QOt(ScAp		(A.substring(0,Prefx_IndX))),
				Sufx=QOt(ScAp		(A.substring(A.length()-Sufx_IndX))),
			   A_Mid=	 ScAp_Braket(A.substring(Prefx_IndX,A.length()-Sufx_IndX)),
			   B_Mid=	 ScAp_Braket(B.substring(Prefx_IndX,B.length()-Sufx_IndX)),
			   Prefx_Styl=ROp(Prefx,A_Mid,B_Mid,Sufx),
				Sufx_Styl=ROp(ScAp_Braket(A.substring(0,A.length()-Sufx_IndX)),
							  ScAp_Braket(B.substring(0,B.length()-Sufx_IndX)),
													   Sufx);

		return (Prefx_Styl.length()<
		 		 Sufx_Styl.length()||true)?
				Prefx_Styl:
				 Sufx_Styl;
	}
	public static void PRs_3Point(String String,int A,int B,int C,
								  String[] Rsult)
	{
		Rsult[0]=String.substring(A,B);
		Rsult[1]=String.substring(B+1,C);
	}
	public static String[] PRs_Ovrlapd_Stringg(String Stringg)
	{
		int StRt,Coma,Nd;
		String Ovrlap;
		String[] Rsult=new String[2];
		if(Stringg.charAt(0)=='{')
		{
			StRt=1;
			Coma=Stringg.indexOf(',',1);
			Nd=Stringg.indexOf('}',Coma);
			PRs_3Point(Stringg,StRt,Coma,Nd,Rsult);
			Ovrlap=Stringg.substring(Nd);
			Rsult[0]=Rsult[0]+Ovrlap;
			Rsult[1]=Rsult[1]+Ovrlap;
		}
		else
		{
			Nd=Stringg.length()-1;
			if(Stringg.charAt(Nd)=='}')
			{
				Coma=Stringg.lastIndexOf(',',Nd-1);
				StRt=Stringg.lastIndexOf('{',Coma);
				PRs_3Point(Stringg,StRt,Coma,Nd,Rsult);
				Ovrlap=Stringg.substring(0,StRt);
				Rsult[0]=Ovrlap+Rsult[0];
				Rsult[1]=Ovrlap+Rsult[1];
			}
			else
			{throw new RuntimeException("Unparsable.");}
		}

		return Rsult;
	}
	/**
	 * Given A compressed form like
	 *   "CC.$.1$1.{Bool$,$Bool}"
	 * or "{AAB,AAC}BBB"
	 * returns the two original IDs.
	 */
	public static void DcomprS_Ovrlap(String String,
									  String[] Rsult)
	{
		String=UnScAp(String);

		int open =String.indexOf('{'),
			close=String.lastIndexOf('}');
		if(	open<0||close<0||close<open)
		{throw new IllegalArgumentException("Not A compressed string: "+String);}

		//The Dlimitr that splits inside the braces
		int Dlimitr=String.indexOf('\"',open);
		if(Dlimitr<0||Dlimitr>close)
		{throw new IllegalArgumentException("Bad Dlimitr in: "+String);}

		String A,B;
		//Case 1: form=PREFIX+"{midA,midB}"+SUFFIX
		if(open>0)
		{
			String prefix=String.substring(0,open);
			String suffix=String.substring(close+1);
			String midA  =String.substring(open+1,Dlimitr);
			String midB  =String.substring(Dlimitr+1,close);
			A=prefix+midA+suffix;
			B=prefix+midB+suffix;
		}
		//Case 2: form="{"+PREFIX_A+","+PREFIX_B+"}"+SUFFIX
		else
		{
			String suffix=String.substring(close+1);
			String body  =String.substring(1, close);
			String[] parts=body.split("\"", 2);
			A=parts[0]+suffix;
			B=parts[1]+suffix;
		}

		Rsult[0]=A;
		Rsult[1]=B;
	}
		public static String[] DcomprS_Ovrlap(String String)
		{
			String[] Rsult=new String[2];

			DcomprS_Ovrlap(String,Rsult);

			return Rsult;
		}
	//</editor-fold>
	public static class ApNdr
	{
		public String ApNdx;
			public void ApNd(StringBuilder To)
			{To.append(ApNdx);}
			public static void ApNd(StringBuilder To,String String,String ApNdx)
			{
				To.append(String);
				To.append(ApNdx);
			}
			public static void ApNd(StringBuilder To,char ChR,String ApNdx)
			{
				To.append(ChR);
				To.append(ApNdx);
			}
			public void ApNd(StringBuilder To,String String)
			{ApNd(To,String,ApNdx);}
			public void ApNd(StringBuilder To,char ChR)
			{ApNd(To,ChR,ApNdx);}

		public ApNdr(String ApNdx)
		{this.ApNdx=ApNdx;}
	}
	public static void Print_IndNtd_LIn(String IndNt,String TXt,StringBuilder To)
	{
		To.append(IndNt);
		To.append(TXt);
		To.append('\n');
	}
	public static void Print_IndNtd_LIn(String IndNt,char ChR,StringBuilder To)
	{
		To.append(IndNt);
		To.append(ChR);
		To.append('\n');
	}
	public static final ApNdr
		SpAc=new ApNdr(" "),
		LIn=new ApNdr("\n");

	public static String Get_Last=", so last is ",Out_O_Bound="out of bounds for length";
	public static String Out_O_Bound_StAtmnt(int LNg)
	{return Out_O_Bound+' '+LNg;}
	public static String Nth_No(int N,String Typ,Object[] List,int LNg)
	{
		return Nth_String(N,Typ)+", but "+Out_O_Bound_StAtmnt(LNg)+((LNg>0)?Get_Last+QOt(List[LNg-1]):
																			MpT);
	}
	public static String Nth_No(int N,String Typ,List<?> List,int LNg)
	{
		return Nth_String(N,Typ)+", but "+Out_O_Bound_StAtmnt(LNg)+((LNg>0)?Get_Last+QOt(List.get(LNg-1)):
																			MpT);
	}
	public static String Nth_Err(int N,String Typ,List<?> List)
	{
		int		  LNg=List.size();

		return (N<LNg)?Nth_String(N,Typ,List):
					   Nth_No(N,Typ,List,LNg);
	}
	public static String Nth_Err(int N,String Typ,Object[] List)
	{
		int		  LNg=List.length;

		return (N<LNg)?Nth_String(N,Typ,List):
					   Nth_No(N,Typ,List,LNg);
	}

	@Finishd(Is_Finishd=true)
	public Class<?> Try_For_NAm(String AdrS)
	{
		try
		{	return forName(AdrS);}
		catch(ClassNotFoundException   X)
		{	throw new RuntimeException(X);}
	}
}