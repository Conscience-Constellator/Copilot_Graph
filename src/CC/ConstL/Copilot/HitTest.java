package CC.ConstL.Copilot;

public class HitTest
{
	/**
	 * Returns the shortest distance from point (px,py) to the segment [A→B].
	 */
	public static double pointToSegmentDist(
		double px, double py,
		double x1, double y1,
		double x2, double y2)
	{
		double vx = px - x1;
		double vy = py - y1;
		double ux = x2 - x1;
		double uy = y2 - y1;

		double len2 = ux*ux + uy*uy;
		double t = (len2 == 0)
				 ? 0                                  // A==B
				 : (vx*ux + vy*uy) / len2;
		t = Math.max(0, Math.min(1, t));           // clamp to segment

		double cx = x1 + t * ux;
		double cy = y1 + t * uy;
		// return actual distance
		return Math.hypot(px - cx, py - cy);
	}

	/**
	 * True if (px,py) is within 'tol' pixels of segment [A→B].
	 */
	public static boolean isNearSegment(
		double px, double py,
		double x1, double y1,
		double x2, double y2,
		double tol)
	{
		return pointToSegmentDist(px, py, x1, y1, x2, y2) <= tol;
	}
}
