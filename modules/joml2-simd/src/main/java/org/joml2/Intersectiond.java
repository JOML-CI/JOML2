// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2;
import org.joml2.internal.types.Double2Impl;
import org.joml2.internal.types.Double3Impl;
import org.joml2.internal.types.DoubleAABBImpl;
import org.joml2.internal.types.DoubleRayImpl;
import org.joml2.internal.types.DoubleSphereImpl;

public class Intersectiond {

    /**
     * The closest point lies on vertex 0. See {@link #findClosestPointOnTriangle} and
     * {@link #intersectSweptSphereTriangle}.
     */
    public static final int POINT_ON_TRIANGLE_VERTEX_0 = 1;
    /**
     * The closest point lies on vertex 1. See {@link #findClosestPointOnTriangle} and
     * {@link #intersectSweptSphereTriangle}.
     */
    public static final int POINT_ON_TRIANGLE_VERTEX_1 = 2;
    /**
     * The closest point lies on vertex 2. See {@link #findClosestPointOnTriangle} and
     * {@link #intersectSweptSphereTriangle}.
     */
    public static final int POINT_ON_TRIANGLE_VERTEX_2 = 3;

    /**
     * The closest point lies on the edge between vertices 0 and 1. See
     * {@link #findClosestPointOnTriangle} and {@link #intersectSweptSphereTriangle}.
     */
    public static final int POINT_ON_TRIANGLE_EDGE_01 = 4;
    /**
     * The closest point lies on the edge between vertices 1 and 2. See
     * {@link #findClosestPointOnTriangle} and {@link #intersectSweptSphereTriangle}.
     */
    public static final int POINT_ON_TRIANGLE_EDGE_12 = 5;
    /**
     * The closest point lies on the edge between vertices 2 and 0. See
     * {@link #findClosestPointOnTriangle} and {@link #intersectSweptSphereTriangle}.
     */
    public static final int POINT_ON_TRIANGLE_EDGE_20 = 6;

    /**
     * The closest point lies on the triangle's face. See {@link #findClosestPointOnTriangle} and
     * {@link #intersectSweptSphereTriangle}.
     */
    public static final int POINT_ON_TRIANGLE_FACE = 7;

    /**
     * The ray hits the side with the minimum x coordinate. See {@link #intersectRayAar}.
     */
    public static final int AAR_SIDE_MINX = 0;
    /**
     * The ray hits the side with the minimum y coordinate. See {@link #intersectRayAar}.
     */
    public static final int AAR_SIDE_MINY = 1;
    /**
     * The ray hits the side with the maximum x coordinate. See {@link #intersectRayAar}.
     */
    public static final int AAR_SIDE_MAXX = 2;
    /**
     * The ray hits the side with the maximum y coordinate. See {@link #intersectRayAar}.
     */
    public static final int AAR_SIDE_MAXY = 3;

    /**
     * The segment misses the box or rectangle. See {@link #intersectLineSegmentAabb} and
     * {@link #intersectLineSegmentAar}.
     */
    public static final int OUTSIDE = -1;
    /**
     * One endpoint lies inside the box or rectangle. See {@link #intersectLineSegmentAabb} and
     * {@link #intersectLineSegmentAar}.
     */
    public static final int ONE_INTERSECTION = 1;
    /**
     * The segment crosses two sides or lies along an edge or face. See
     * {@link #intersectLineSegmentAabb} and {@link #intersectLineSegmentAar}.
     */
    public static final int TWO_INTERSECTION = 2;
    /**
     * The entire segment lies inside the box or rectangle. See {@link #intersectLineSegmentAabb}
     * and {@link #intersectLineSegmentAar}.
     */
    public static final int INSIDE = 3;

    /**
     * Test whether the plane {@code a*x + b*y + c*z + d = 0} intersects the sphere.
     * <p>
     * See <a href="http://math.stackexchange.com/questions/943383/determine-circle-of-intersection-of-plane-and-sphere">Finding the circle where a plane cuts a sphere</a>.
     * <p>
     * Valid input: {@code (a, b, c)} must be non-zero; {@code radius} must not be negative.
     *
     * @param a the x coefficient in the plane equation
     * @param b the y coefficient in the plane equation
     * @param c the z coefficient in the plane equation
     * @param d the constant in the plane equation
     * @param centerX the x coordinate of the sphere's center
     * @param centerY the y coordinate of the sphere's center
     * @param centerZ the z coordinate of the sphere's center
     * @param radius the radius of the sphere
     * @return <code>true</code> if the plane intersects the sphere
     */
    public static boolean testPlaneSphere(
            double a, double b, double c, double d,
            double centerX, double centerY, double centerZ, double radius) {
        return IntersectionGend.testPlaneSphere(a, b, c, d, centerX, centerY, centerZ, radius);
    }


    /**
     * Find the circle where the plane {@code a*x + b*y + c*z + d = 0} cuts the sphere. Store the
     * center in {@code (x, y, z)} and the radius in {@code w}. A tangent plane gives a radius of
     * zero.
     * <p>
     * See <a href="http://math.stackexchange.com/questions/943383/determine-circle-of-intersection-of-plane-and-sphere">Finding the circle where a plane cuts a sphere</a>.
     * <p>
     * Valid input: {@code (a, b, c)} must be non-zero; {@code radius} must not be negative.
     *
     * @param a the x coefficient in the plane equation
     * @param b the y coefficient in the plane equation
     * @param c the z coefficient in the plane equation
     * @param d the constant in the plane equation
     * @param centerX the x coordinate of the sphere's center
     * @param centerY the y coordinate of the sphere's center
     * @param centerZ the z coordinate of the sphere's center
     * @param radius the radius of the sphere
     * @param intersectionCenterAndRadius receives the circle center in {@code (x, y, z)}
     *         and the radius in {@code w}
     * @return <code>true</code> if the plane intersects the sphere
     */
    public static boolean intersectPlaneSphere(
            double a, double b, double c, double d,
            double centerX, double centerY, double centerZ, double radius,
            @Mutated Double4 intersectionCenterAndRadius) {
        return IntersectionGend.intersectPlaneSphere(a, b, c, d, centerX, centerY, centerZ, radius, intersectionCenterAndRadius);
    }

    /**
     * Find where a moving sphere meets the plane {@code a*x + b*y + c*z + d = 0}. Use a unit
     * normal. Store the contact point in {@code (x, y, z)} and the time of contact in {@code w}.
     * If the sphere already touches or overlaps the plane, the method stores its center and time
     * zero.
     * <p>
     * See <i>Real-Time Collision Detection</i>, chapter 5.5.3 "Intersecting Moving Sphere Against
     * Plane".
     * <p>
     * Valid input: {@code (a, b, c)} must have unit length; {@code radius} must not be negative.
     *
     * @param a the x coefficient in the plane equation
     * @param b the y coefficient in the plane equation
     * @param c the z coefficient in the plane equation
     * @param d the constant in the plane equation
     * @param cX the initial x coordinate of the sphere's center
     * @param cY the initial y coordinate of the sphere's center
     * @param cZ the initial z coordinate of the sphere's center
     * @param radius the sphere's radius
     * @param vX the x component of the sphere's velocity
     * @param vY the y component of the sphere's velocity
     * @param vZ the z component of the sphere's velocity
     * @param pointAndTime receives the point and time of intersection (if any)
     * @return <code>true</code> if the sphere intersects the plane
     */
    public static boolean intersectPlaneSweptSphere(
            double a, double b, double c, double d,
            double cX, double cY, double cZ, double radius,
            double vX, double vY, double vZ,
            @Mutated Double4 pointAndTime) {
        // Compute distance of sphere center to plane
        return IntersectionGend.intersectPlaneSweptSphere(a, b, c, d, cX, cY, cZ, radius, vX, vY, vZ, pointAndTime);
    }

    /**
     * Test whether the sphere meets the plane as its center moves from the start to the end
     * position. The plane {@code a*x + b*y + c*z + d = 0} must have a unit normal.
     * <p>
     * See <i>Real-Time Collision Detection</i>, chapter 5.5.3 "Intersecting Moving Sphere Against
     * Plane".
     * <p>
     * Valid input: {@code (a, b, c)} must have unit length; {@code r} must not be negative.
     *
     * @param a the x coefficient in the plane equation
     * @param b the y coefficient in the plane equation
     * @param c the z coefficient in the plane equation
     * @param d the constant in the plane equation
     * @param t0X the x coordinate of the start position of the sphere
     * @param t0Y the y coordinate of the start position of the sphere
     * @param t0Z the z coordinate of the start position of the sphere
     * @param r the sphere's radius
     * @param t1X the x coordinate of the end position of the sphere
     * @param t1Y the y coordinate of the end position of the sphere
     * @param t1Z the z coordinate of the end position of the sphere
     * @return <code>true</code> if the sphere intersects the plane
     */
    public static boolean testPlaneSweptSphere(
            double a, double b, double c, double d,
            double t0X, double t0Y, double t0Z, double r,
            double t1X, double t1Y, double t1Z) {
        return IntersectionGend.testPlaneSweptSphere(a, b, c, d, t0X, t0Y, t0Z, r, t1X, t1Y, t1Z);
    }

    /**
     * Test whether the axis-aligned box intersects the plane {@code a*x + b*y + c*z + d = 0}.
     * <p>
     * See <a href="http://www.lighthouse3d.com/tutorials/view-frustum-culling/geometric-approach-testing-boxes-ii/">Testing boxes against frustum planes</a>.
     * <p>
     * Valid input: {@code (minX, minY, minZ)} must not exceed {@code (maxX, maxY, maxZ)} in any
     * component; {@code (a, b, c)} must be non-zero.
     *
     * @param minX the minimum x coordinate of the box
     * @param minY the minimum y coordinate of the box
     * @param minZ the minimum z coordinate of the box
     * @param maxX the maximum x coordinate of the box
     * @param maxY the maximum y coordinate of the box
     * @param maxZ the maximum z coordinate of the box
     * @param a the x coefficient in the plane equation
     * @param b the y coefficient in the plane equation
     * @param c the z coefficient in the plane equation
     * @param d the constant in the plane equation
     * @return <code>true</code> if the axis-aligned box intersects the plane
     */
    public static boolean testAabbPlane(
            double minX, double minY, double minZ,
            double maxX, double maxY, double maxZ,
            double a, double b, double c, double d) {
        return IntersectionGend.testAabbPlane(minX, minY, minZ, maxX, maxY, maxZ, a, b, c, d);
    }


    /**
     * Test whether the axis-aligned box intersects the plane {@code a*x + b*y + c*z + d = 0}.
     * <p>
     * See <a href="http://www.lighthouse3d.com/tutorials/view-frustum-culling/geometric-approach-testing-boxes-ii/">Testing boxes against frustum planes</a>.
     * <p>
     * Valid input: {@code min} must not exceed {@code max} in any component; {@code (a, b, c)}
     * must be non-zero.
     *
     * @param min the minimum corner of the axis-aligned box
     * @param max the maximum corner of the axis-aligned box
     * @param a the x coefficient in the plane equation
     * @param b the y coefficient in the plane equation
     * @param c the z coefficient in the plane equation
     * @param d the constant in the plane equation
     * @return <code>true</code> if the axis-aligned box intersects the plane
     */
    public static boolean testAabbPlane(Double3R min, Double3R max, double a, double b, double c, double d) {
        double[] minData = ((Double3Impl) min).data;
        double[] maxData = ((Double3Impl) max).data;
        return testAabbPlane(minData[0], minData[1], minData[2], maxData[0], maxData[1], maxData[2], a, b, c, d);
    }

    /**
     * Test whether two axis-aligned boxes intersect.
     * <p>
     * Valid input: {@code (minXA, minYA, minZA)} must not exceed {@code (maxXA, maxYA, maxZA)} in
     * any component; {@code (minXB, minYB, minZB)} must not exceed {@code (maxXB, maxYB, maxZB)}
     * in any component.
     *
     * @param minXA the x coordinate of the minimum corner of the first axis-aligned box
     * @param minYA the y coordinate of the minimum corner of the first axis-aligned box
     * @param minZA the z coordinate of the minimum corner of the first axis-aligned box
     * @param maxXA the x coordinate of the maximum corner of the first axis-aligned box
     * @param maxYA the y coordinate of the maximum corner of the first axis-aligned box
     * @param maxZA the z coordinate of the maximum corner of the first axis-aligned box
     * @param minXB the x coordinate of the minimum corner of the second axis-aligned box
     * @param minYB the y coordinate of the minimum corner of the second axis-aligned box
     * @param minZB the z coordinate of the minimum corner of the second axis-aligned box
     * @param maxXB the x coordinate of the maximum corner of the second axis-aligned box
     * @param maxYB the y coordinate of the maximum corner of the second axis-aligned box
     * @param maxZB the z coordinate of the maximum corner of the second axis-aligned box
     * @return <code>true</code> if both axis-aligned boxes intersect
     */
    public static boolean testAabbAabb(
            double minXA, double minYA, double minZA,
            double maxXA, double maxYA, double maxZA,
            double minXB, double minYB, double minZB,
            double maxXB, double maxYB, double maxZB) {
        return IntersectionGend.testAabbAabb(minXA, minYA, minZA, maxXA, maxYA, maxZA,
                minXB, minYB, minZB, maxXB, maxYB, maxZB);
    }

    /**
     * Test whether two axis-aligned boxes intersect.
     * <p>
     * Valid input: {@code minA} must not exceed {@code maxA} in any component; {@code minB} must
     * not exceed {@code maxB} in any component.
     *
     * @param minA the minimum corner of the first axis-aligned box
     * @param maxA the maximum corner of the first axis-aligned box
     * @param minB the minimum corner of the second axis-aligned box
     * @param maxB the maximum corner of the second axis-aligned box
     * @return <code>true</code> if both axis-aligned boxes intersect
     */
    public static boolean testAabbAabb(Double3R minA, Double3R maxA, Double3R minB, Double3R maxB) {
        double[] minAData = ((Double3Impl) minA).data;
        double[] maxAData = ((Double3Impl) maxA).data;
        double[] minBData = ((Double3Impl) minB).data;
        double[] maxBData = ((Double3Impl) maxB).data;
        return testAabbAabb(minAData[0], minAData[1], minAData[2], maxAData[0], maxAData[1], maxAData[2], minBData[0], minBData[1], minBData[2], maxBData[0], maxBData[1], maxBData[2]);
    }

    /**
     * Test whether two axis-aligned boxes intersect.
     * <p>
     * Valid input: the minimum corner of {@code aabb1} must not exceed the maximum corner of
     * {@code aabb1} in any component; the minimum corner of {@code aabb2} must not exceed the
     * maximum corner of {@code aabb2} in any component.
     *
     * @param aabb1 the first AABB
     * @param aabb2 the second AABB
     * @return <code>true</code> if both axis-aligned boxes intersect
     */
    public static boolean testAabbAabb(DoubleAABBR aabb1, DoubleAABBR aabb2) {
        double[] aabb1Data = ((DoubleAABBImpl) aabb1).data;
        double[] aabb2Data = ((DoubleAABBImpl) aabb2).data;
        return testAabbAabb(aabb1Data[0], aabb1Data[1], aabb1Data[2], aabb1Data[3], aabb1Data[4], aabb1Data[5], aabb2Data[0], aabb2Data[1], aabb2Data[2], aabb2Data[3], aabb2Data[4], aabb2Data[5]);
    }

    /**
     * Test whether moving box A intersects stationary box B during {@code t} in {@code [0, 1]}.
     * The slab test casts a ray against the Minkowski-expanded box. As in {@link #testRayAabb},
     * grazing contact alone does not count.
     * <p>
     * Valid input: {@code (minXA, minYA, minZA)} must not exceed {@code (maxXA, maxYA, maxZA)} in
     * any component; {@code (minXB, minYB, minZB)} must not exceed {@code (maxXB, maxYB, maxZB)}
     * in any component.
     *
     * @param minXA the x coordinate of the minimum corner of the moving axis-aligned box
     * @param minYA the y coordinate of the minimum corner of the moving axis-aligned box
     * @param minZA the z coordinate of the minimum corner of the moving axis-aligned box
     * @param maxXA the x coordinate of the maximum corner of the moving axis-aligned box
     * @param maxYA the y coordinate of the maximum corner of the moving axis-aligned box
     * @param maxZA the z coordinate of the maximum corner of the moving axis-aligned box
     * @param velocityX the x component of the translation applied over the step
     * @param velocityY the y component of the translation applied over the step
     * @param velocityZ the z component of the translation applied over the step
     * @param minXB the x coordinate of the minimum corner of the static axis-aligned box
     * @param minYB the y coordinate of the minimum corner of the static axis-aligned box
     * @param minZB the z coordinate of the minimum corner of the static axis-aligned box
     * @param maxXB the x coordinate of the maximum corner of the static axis-aligned box
     * @param maxYB the y coordinate of the maximum corner of the static axis-aligned box
     * @param maxZB the z coordinate of the maximum corner of the static axis-aligned box
     * @return <code>true</code> if the moving box meets the static box within the step
     */
    public static boolean testMovingAabbAabb(
            double minXA, double minYA, double minZA,
            double maxXA, double maxYA, double maxZA,
            double velocityX, double velocityY, double velocityZ,
            double minXB, double minYB, double minZB,
            double maxXB, double maxYB, double maxZB) {
        return IntersectionGend.testMovingAabbAabb(minXA, minYA, minZA, maxXA, maxYA, maxZA,
                velocityX, velocityY, velocityZ, minXB, minYB, minZB, maxXB, maxYB, maxZB);
    }

    /**
     * Test whether moving box A intersects stationary box B during {@code t} in {@code [0, 1]}.
     * The slab test casts a ray against the Minkowski-expanded box. As in {@link #testRayAabb},
     * grazing contact alone does not count.
     * <p>
     * Valid input: {@code minA} must not exceed {@code maxA} in any component; {@code minB} must
     * not exceed {@code maxB} in any component.
     *
     * @param minA the minimum corner of the moving axis-aligned box
     * @param maxA the maximum corner of the moving axis-aligned box
     * @param velocity the translation applied to the moving box over the step
     * @param minB the minimum corner of the static axis-aligned box
     * @param maxB the maximum corner of the static axis-aligned box
     * @return <code>true</code> if the moving box meets the static box within the step
     */
    public static boolean testMovingAabbAabb(Double3R minA, Double3R maxA, Double3R velocity, Double3R minB, Double3R maxB) {
        double[] minAData = ((Double3Impl) minA).data;
        double[] maxAData = ((Double3Impl) maxA).data;
        double[] velocityData = ((Double3Impl) velocity).data;
        double[] minBData = ((Double3Impl) minB).data;
        double[] maxBData = ((Double3Impl) maxB).data;
        return testMovingAabbAabb(minAData[0], minAData[1], minAData[2], maxAData[0], maxAData[1], maxAData[2],
                velocityData[0], velocityData[1], velocityData[2], minBData[0], minBData[1], minBData[2], maxBData[0], maxBData[1], maxBData[2]);
    }

    /**
     * Test whether moving box A intersects stationary box B during {@code t} in {@code [0, 1]}.
     * The slab test casts a ray against the Minkowski-expanded box. As in {@link #testRayAabb},
     * grazing contact alone does not count.
     * <p>
     * Valid input: the minimum corner of {@code a} must not exceed the maximum corner of
     * {@code a} in any component; the minimum corner of {@code b} must not exceed the maximum
     * corner of {@code b} in any component.
     *
     * @param a the moving AABB
     * @param velocity the translation applied to <code>a</code> over the step
     * @param b the static AABB
     * @return <code>true</code> if the moving box meets the static box within the step
     */
    public static boolean testMovingAabbAabb(DoubleAABBR a, Double3R velocity, DoubleAABBR b) {
        double[] aData = ((DoubleAABBImpl) a).data;
        double[] velocityData = ((Double3Impl) velocity).data;
        double[] bData = ((DoubleAABBImpl) b).data;
        return testMovingAabbAabb(aData[0], aData[1], aData[2], aData[3], aData[4], aData[5],
                velocityData[0], velocityData[1], velocityData[2], bData[0], bData[1], bData[2], bData[3], bData[4], bData[5]);
    }

    /**
     * Test whether two oriented boxes intersect. Each box has a center, three orthonormal axes
     * and a half-size along each axis.
     * <p>
     * See <i>Real-Time Collision Detection</i>, chapter 4.4.1 "OBB-OBB Intersection".
     * <p>
     * Valid input: {@code b0uX}, {@code b0uY} and {@code b0uZ} must be orthonormal; each
     * component of {@code b0hs} must not be negative; {@code b1uX}, {@code b1uY} and {@code b1uZ}
     * must be orthonormal; each component of {@code b1hs} must not be negative.
     *
     * @param b0c the center of the first box
     * @param b0uX the local X unit vector of the first box
     * @param b0uY the local Y unit vector of the first box
     * @param b0uZ the local Z unit vector of the first box
     * @param b0hs the half-size of the first box
     * @param b1c the center of the second box
     * @param b1uX the local X unit vector of the second box
     * @param b1uY the local Y unit vector of the second box
     * @param b1uZ the local Z unit vector of the second box
     * @param b1hs the half-size of the second box
     * @return <code>true</code> if both boxes intersect
     */
    public static boolean testObOb(
            Double3R b0c, Double3R b0uX, Double3R b0uY, Double3R b0uZ, Double3R b0hs,
            Double3R b1c, Double3R b1uX, Double3R b1uY, Double3R b1uZ, Double3R b1hs) {
                double[] b0cData = ((Double3Impl) b0c).data;
                double[] b0uXData = ((Double3Impl) b0uX).data;
                double[] b0uYData = ((Double3Impl) b0uY).data;
                double[] b0uZData = ((Double3Impl) b0uZ).data;
                double[] b0hsData = ((Double3Impl) b0hs).data;
                double[] b1cData = ((Double3Impl) b1c).data;
                double[] b1uXData = ((Double3Impl) b1uX).data;
                double[] b1uYData = ((Double3Impl) b1uY).data;
                double[] b1uZData = ((Double3Impl) b1uZ).data;
                double[] b1hsData = ((Double3Impl) b1hs).data;
        return testObOb(
                b0cData[0], b0cData[1], b0cData[2], b0uXData[0], b0uXData[1], b0uXData[2], b0uYData[0], b0uYData[1], b0uYData[2], b0uZData[0], b0uZData[1], b0uZData[2], b0hsData[0], b0hsData[1], b0hsData[2],
                b1cData[0], b1cData[1], b1cData[2], b1uXData[0], b1uXData[1], b1uXData[2], b1uYData[0], b1uYData[1], b1uYData[2], b1uZData[0], b1uZData[1], b1uZData[2], b1hsData[0], b1hsData[1], b1hsData[2]);
    }

    /**
     * Test whether two oriented boxes intersect. Each box has a center, three orthonormal axes
     * and a half-size along each axis.
     * <p>
     * See <i>Real-Time Collision Detection</i>, chapter 4.4.1 "OBB-OBB Intersection".
     * <p>
     * Valid input: {@code b0uX}, {@code b0uY} and {@code b0uZ} must be orthonormal; each
     * component of {@code b0hs} must not be negative; {@code b1uX}, {@code b1uY} and {@code b1uZ}
     * must be orthonormal; each component of {@code b1hs} must not be negative; {@code epsilon}
     * must not be negative.
     *
     * @param b0c the center of the first box
     * @param b0uX the local X unit vector of the first box
     * @param b0uY the local Y unit vector of the first box
     * @param b0uZ the local Z unit vector of the first box
     * @param b0hs the half-size of the first box
     * @param b1c the center of the second box
     * @param b1uX the local X unit vector of the second box
     * @param b1uY the local Y unit vector of the second box
     * @param b1uZ the local Z unit vector of the second box
     * @param b1hs the half-size of the second box
     * @param epsilon the bias added to each absolute rotation term to handle nearly
     *         parallel edges. A larger bias makes the test more conservative. The default is
     *         {@code 1e-8}
     * @return <code>true</code> if both boxes intersect
     */
    public static boolean testObOb(
            Double3R b0c, Double3R b0uX, Double3R b0uY, Double3R b0uZ, Double3R b0hs,
            Double3R b1c, Double3R b1uX, Double3R b1uY, Double3R b1uZ, Double3R b1hs, double epsilon) {
                double[] b0cData = ((Double3Impl) b0c).data;
                double[] b0uXData = ((Double3Impl) b0uX).data;
                double[] b0uYData = ((Double3Impl) b0uY).data;
                double[] b0uZData = ((Double3Impl) b0uZ).data;
                double[] b0hsData = ((Double3Impl) b0hs).data;
                double[] b1cData = ((Double3Impl) b1c).data;
                double[] b1uXData = ((Double3Impl) b1uX).data;
                double[] b1uYData = ((Double3Impl) b1uY).data;
                double[] b1uZData = ((Double3Impl) b1uZ).data;
                double[] b1hsData = ((Double3Impl) b1hs).data;
        return testObOb(
                b0cData[0], b0cData[1], b0cData[2], b0uXData[0], b0uXData[1], b0uXData[2], b0uYData[0], b0uYData[1], b0uYData[2], b0uZData[0], b0uZData[1], b0uZData[2], b0hsData[0], b0hsData[1], b0hsData[2],
                b1cData[0], b1cData[1], b1cData[2], b1uXData[0], b1uXData[1], b1uXData[2], b1uYData[0], b1uYData[1], b1uYData[2], b1uZData[0], b1uZData[1], b1uZData[2], b1hsData[0], b1hsData[1], b1hsData[2], epsilon);
    }

    /**
     * Test whether two oriented boxes intersect. Each box has a center, three orthonormal axes
     * and a half-size along each axis.
     * <p>
     * See <i>Real-Time Collision Detection</i>, chapter 4.4.1 "OBB-OBB Intersection".
     * <p>
     * Valid input: {@code (b0uXx, b0uXy, b0uXz)}, {@code (b0uYx, b0uYy, b0uYz)} and
     * {@code (b0uZx, b0uZy, b0uZz)} must be orthonormal; each component of
     * {@code (b0hsX, b0hsY, b0hsZ)} must not be negative; {@code (b1uXx, b1uXy, b1uXz)},
     * {@code (b1uYx, b1uYy, b1uYz)} and {@code (b1uZx, b1uZy, b1uZz)} must be orthonormal; each
     * component of {@code (b1hsX, b1hsY, b1hsZ)} must not be negative.
     *
     * @param b0cX the x coordinate of the center of the first box
     * @param b0cY the y coordinate of the center of the first box
     * @param b0cZ the z coordinate of the center of the first box
     * @param b0uXx the x coordinate of the local X unit vector of the first box
     * @param b0uXy the y coordinate of the local X unit vector of the first box
     * @param b0uXz the z coordinate of the local X unit vector of the first box
     * @param b0uYx the x coordinate of the local Y unit vector of the first box
     * @param b0uYy the y coordinate of the local Y unit vector of the first box
     * @param b0uYz the z coordinate of the local Y unit vector of the first box
     * @param b0uZx the x coordinate of the local Z unit vector of the first box
     * @param b0uZy the y coordinate of the local Z unit vector of the first box
     * @param b0uZz the z coordinate of the local Z unit vector of the first box
     * @param b0hsX the half-size of the first box along its local X axis
     * @param b0hsY the half-size of the first box along its local Y axis
     * @param b0hsZ the half-size of the first box along its local Z axis
     * @param b1cX the x coordinate of the center of the second box
     * @param b1cY the y coordinate of the center of the second box
     * @param b1cZ the z coordinate of the center of the second box
     * @param b1uXx the x coordinate of the local X unit vector of the second box
     * @param b1uXy the y coordinate of the local X unit vector of the second box
     * @param b1uXz the z coordinate of the local X unit vector of the second box
     * @param b1uYx the x coordinate of the local Y unit vector of the second box
     * @param b1uYy the y coordinate of the local Y unit vector of the second box
     * @param b1uYz the z coordinate of the local Y unit vector of the second box
     * @param b1uZx the x coordinate of the local Z unit vector of the second box
     * @param b1uZy the y coordinate of the local Z unit vector of the second box
     * @param b1uZz the z coordinate of the local Z unit vector of the second box
     * @param b1hsX the half-size of the second box along its local X axis
     * @param b1hsY the half-size of the second box along its local Y axis
     * @param b1hsZ the half-size of the second box along its local Z axis
     * @return <code>true</code> if both boxes intersect
     */
    public static boolean testObOb(
            double b0cX, double b0cY, double b0cZ, double b0uXx, double b0uXy, double b0uXz, double b0uYx, double b0uYy, double b0uYz, double b0uZx, double b0uZy, double b0uZz, double b0hsX, double b0hsY, double b0hsZ,
            double b1cX, double b1cY, double b1cZ, double b1uXx, double b1uXy, double b1uXz, double b1uYx, double b1uYy, double b1uYz, double b1uZx, double b1uZy, double b1uZz, double b1hsX, double b1hsY, double b1hsZ) {
        return IntersectionGend.testObOb(b0cX, b0cY, b0cZ, b0uXx, b0uXy, b0uXz, b0uYx, b0uYy, b0uYz, b0uZx, b0uZy, b0uZz, b0hsX, b0hsY, b0hsZ, b1cX, b1cY, b1cZ, b1uXx, b1uXy, b1uXz, b1uYx, b1uYy, b1uYz, b1uZx, b1uZy, b1uZz, b1hsX, b1hsY, b1hsZ);
    }

    /**
     * Test whether two oriented boxes intersect. Each box has a center, three orthonormal axes
     * and a half-size along each axis.
     * <p>
     * See <i>Real-Time Collision Detection</i>, chapter 4.4.1 "OBB-OBB Intersection".
     * <p>
     * Valid input: {@code (b0uXx, b0uXy, b0uXz)}, {@code (b0uYx, b0uYy, b0uYz)} and
     * {@code (b0uZx, b0uZy, b0uZz)} must be orthonormal; each component of
     * {@code (b0hsX, b0hsY, b0hsZ)} must not be negative; {@code (b1uXx, b1uXy, b1uXz)},
     * {@code (b1uYx, b1uYy, b1uYz)} and {@code (b1uZx, b1uZy, b1uZz)} must be orthonormal; each
     * component of {@code (b1hsX, b1hsY, b1hsZ)} must not be negative; {@code epsilon} must not
     * be negative.
     *
     * @param b0cX the x coordinate of the center of the first box
     * @param b0cY the y coordinate of the center of the first box
     * @param b0cZ the z coordinate of the center of the first box
     * @param b0uXx the x coordinate of the local X unit vector of the first box
     * @param b0uXy the y coordinate of the local X unit vector of the first box
     * @param b0uXz the z coordinate of the local X unit vector of the first box
     * @param b0uYx the x coordinate of the local Y unit vector of the first box
     * @param b0uYy the y coordinate of the local Y unit vector of the first box
     * @param b0uYz the z coordinate of the local Y unit vector of the first box
     * @param b0uZx the x coordinate of the local Z unit vector of the first box
     * @param b0uZy the y coordinate of the local Z unit vector of the first box
     * @param b0uZz the z coordinate of the local Z unit vector of the first box
     * @param b0hsX the half-size of the first box along its local X axis
     * @param b0hsY the half-size of the first box along its local Y axis
     * @param b0hsZ the half-size of the first box along its local Z axis
     * @param b1cX the x coordinate of the center of the second box
     * @param b1cY the y coordinate of the center of the second box
     * @param b1cZ the z coordinate of the center of the second box
     * @param b1uXx the x coordinate of the local X unit vector of the second box
     * @param b1uXy the y coordinate of the local X unit vector of the second box
     * @param b1uXz the z coordinate of the local X unit vector of the second box
     * @param b1uYx the x coordinate of the local Y unit vector of the second box
     * @param b1uYy the y coordinate of the local Y unit vector of the second box
     * @param b1uYz the z coordinate of the local Y unit vector of the second box
     * @param b1uZx the x coordinate of the local Z unit vector of the second box
     * @param b1uZy the y coordinate of the local Z unit vector of the second box
     * @param b1uZz the z coordinate of the local Z unit vector of the second box
     * @param b1hsX the half-size of the second box along its local X axis
     * @param b1hsY the half-size of the second box along its local Y axis
     * @param b1hsZ the half-size of the second box along its local Z axis
     * @param epsilon the bias added to each absolute rotation term to handle nearly
     *         parallel edges. A larger bias makes the test more conservative. The default is
     *         {@code 1e-8}
     * @return <code>true</code> if both boxes intersect
     */
    public static boolean testObOb(
            double b0cX, double b0cY, double b0cZ, double b0uXx, double b0uXy, double b0uXz, double b0uYx, double b0uYy, double b0uYz, double b0uZx, double b0uZy, double b0uZz, double b0hsX, double b0hsY, double b0hsZ,
            double b1cX, double b1cY, double b1cZ, double b1uXx, double b1uXy, double b1uXz, double b1uYx, double b1uYy, double b1uYz, double b1uZx, double b1uZy, double b1uZz, double b1hsX, double b1hsY, double b1hsZ, double epsilon) {
        return IntersectionGend.testObOb(b0cX, b0cY, b0cZ, b0uXx, b0uXy, b0uXz, b0uYx, b0uYy, b0uYz, b0uZx, b0uZy, b0uZz, b0hsX, b0hsY, b0hsZ, b1cX, b1cY, b1cZ, b1uXx, b1uXy, b1uXz, b1uYx, b1uYy, b1uYz, b1uZx, b1uZy, b1uZz, b1hsX, b1hsY, b1hsZ, epsilon);
    }

    /**
     * Find the circle where the two spheres meet. Store its center in {@code (x, y, z)} and its
     * radius in {@code w}. Subtract the centers of the spheres to get a normal to the circle.
     * <p>
     * Tangency gives a circle of radius zero. The method returns {@code false} for concentric
     * spheres or when one sphere lies strictly inside the other.
     * <p>
     * See <a href="http://gamedev.stackexchange.com/questions/75756/sphere-sphere-intersection-and-circle-sphere-intersection">Sphere-sphere intersection</a>.
     * <p>
     * Valid input: {@code radiusSquaredA} must not be negative; {@code radiusSquaredB} must not
     * be negative.
     *
     * @param aX the x coordinate of the first sphere's center
     * @param aY the y coordinate of the first sphere's center
     * @param aZ the z coordinate of the first sphere's center
     * @param radiusSquaredA the square of the first sphere's radius
     * @param bX the x coordinate of the second sphere's center
     * @param bY the y coordinate of the second sphere's center
     * @param bZ the z coordinate of the second sphere's center
     * @param radiusSquaredB the square of the second sphere's radius
     * @param centerAndRadiusOfIntersectionCircle receives the center in {@code (x, y, z)}
     *         and the radius in {@code w}
     * @return <code>true</code> if both spheres intersect
     */
    public static boolean intersectSphereSphere(
            double aX, double aY, double aZ, double radiusSquaredA,
            double bX, double bY, double bZ, double radiusSquaredB,
            @Mutated Double4 centerAndRadiusOfIntersectionCircle) {
        return IntersectionGend.intersectSphereSphere(aX, aY, aZ, radiusSquaredA, bX, bY, bZ, radiusSquaredB, centerAndRadiusOfIntersectionCircle);
    }

    /**
     * Find the circle where the two spheres meet. Store its center in {@code (x, y, z)} and its
     * radius in {@code w}. Subtract the centers of the spheres to get a normal to the circle.
     * <p>
     * Tangency gives a circle of radius zero. The method returns {@code false} for concentric
     * spheres or when one sphere lies strictly inside the other.
     * <p>
     * See <a href="http://gamedev.stackexchange.com/questions/75756/sphere-sphere-intersection-and-circle-sphere-intersection">Sphere-sphere intersection</a>.
     * <p>
     * Valid input: {@code radiusSquaredA} must not be negative; {@code radiusSquaredB} must not
     * be negative.
     *
     * @param centerA the first sphere's center
     * @param radiusSquaredA the square of the first sphere's radius
     * @param centerB the second sphere's center
     * @param radiusSquaredB the square of the second sphere's radius
     * @param centerAndRadiusOfIntersectionCircle receives the center in {@code (x, y, z)}
     *         and the radius in {@code w}
     * @return <code>true</code> if both spheres intersect
     */
    public static boolean intersectSphereSphere(Double3R centerA, double radiusSquaredA, Double3R centerB, double radiusSquaredB, @Mutated Double4 centerAndRadiusOfIntersectionCircle) {
        double[] centerAData = ((Double3Impl) centerA).data;
        double[] centerBData = ((Double3Impl) centerB).data;
        return intersectSphereSphere(centerAData[0], centerAData[1], centerAData[2], radiusSquaredA, centerBData[0], centerBData[1], centerBData[2], radiusSquaredB, centerAndRadiusOfIntersectionCircle);
    }

    /**
     * Find the circle where the two spheres meet. Store its center in {@code (x, y, z)} and its
     * radius in {@code w}. Subtract the centers of the spheres to get a normal to the circle.
     * <p>
     * Tangency gives a circle of radius zero. The method returns {@code false} for concentric
     * spheres or when one sphere lies strictly inside the other.
     * <p>
     * See <a href="http://gamedev.stackexchange.com/questions/75756/sphere-sphere-intersection-and-circle-sphere-intersection">Sphere-sphere intersection</a>.
     * <p>
     * Valid input: the radius of {@code sphereA} must not be negative; the radius of
     * {@code sphereB} must not be negative.
     *
     * @param sphereA the first sphere
     * @param sphereB the second sphere
     * @param centerAndRadiusOfIntersectionCircle receives the center in {@code (x, y, z)}
     *         and the radius in {@code w}
     * @return <code>true</code> if both spheres intersect
     */
    public static boolean intersectSphereSphere(DoubleSphereR sphereA, DoubleSphereR sphereB, @Mutated Double4 centerAndRadiusOfIntersectionCircle) {
        double[] sphereAData = ((DoubleSphereImpl) sphereA).data;
        double[] sphereBData = ((DoubleSphereImpl) sphereB).data;
        return intersectSphereSphere(sphereAData[0], sphereAData[1], sphereAData[2], sphereAData[3]*sphereAData[3], sphereBData[0], sphereBData[1], sphereBData[2], sphereBData[3]*sphereBData[3], centerAndRadiusOfIntersectionCircle);
    }

    /**
     * Find the closest point on the triangle to the sphere's center and test for intersection.
     * <p>
     * The method writes the closest point to {@code result} even when the sphere misses.
     * <p>
     * See <i>Real-Time Collision Detection</i>, chapter 5.2.7 "Testing Sphere Against Triangle".
     * <p>
     * Valid input: {@code sR} must not be negative.
     *
     * @param sX the x coordinate of the sphere's center
     * @param sY the y coordinate of the sphere's center
     * @param sZ the z coordinate of the sphere's center
     * @param sR the sphere's radius
     * @param v0X the x coordinate of the first vertex of the triangle
     * @param v0Y the y coordinate of the first vertex of the triangle
     * @param v0Z the z coordinate of the first vertex of the triangle
     * @param v1X the x coordinate of the second vertex of the triangle
     * @param v1Y the y coordinate of the second vertex of the triangle
     * @param v1Z the z coordinate of the second vertex of the triangle
     * @param v2X the x coordinate of the third vertex of the triangle
     * @param v2Y the y coordinate of the third vertex of the triangle
     * @param v2Z the z coordinate of the third vertex of the triangle
     * @param result receives the closest point on the triangle
     * @return one of {@link #POINT_ON_TRIANGLE_VERTEX_0},
     *         {@link #POINT_ON_TRIANGLE_VERTEX_1}, {@link #POINT_ON_TRIANGLE_VERTEX_2},
     *         {@link #POINT_ON_TRIANGLE_EDGE_01}, {@link #POINT_ON_TRIANGLE_EDGE_12},
     *         {@link #POINT_ON_TRIANGLE_EDGE_20} or {@link #POINT_ON_TRIANGLE_FACE} or
     *         <code>0</code>
     */
    public static int intersectSphereTriangle(
            double sX, double sY, double sZ, double sR,
            double v0X, double v0Y, double v0Z,
            double v1X, double v1Y, double v1Z,
            double v2X, double v2Y, double v2Z,
            @Mutated Double3 result) {
                double[] resultData = ((Double3Impl) result).data;
        int closest = findClosestPointOnTriangle(v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, sX, sY, sZ, result);
        double vX = resultData[0] - sX, vY = resultData[1] - sY, vZ = resultData[2] - sZ;
        double dot = vX * vX + vY * vY + vZ * vZ;
        if (dot <= sR * sR) {
            return closest;
        }
        return 0;
    }

    /**
     * Test two spheres for overlap using their squared radii. Tangency and containment both
     * count.
     * <p>
     * See <a href="http://gamedev.stackexchange.com/questions/75756/sphere-sphere-intersection-and-circle-sphere-intersection">Sphere-sphere intersection</a>.
     * <p>
     * Valid input: {@code radiusSquaredA} must not be negative; {@code radiusSquaredB} must not
     * be negative.
     *
     * @param aX the x coordinate of the first sphere's center
     * @param aY the y coordinate of the first sphere's center
     * @param aZ the z coordinate of the first sphere's center
     * @param radiusSquaredA the square of the first sphere's radius
     * @param bX the x coordinate of the second sphere's center
     * @param bY the y coordinate of the second sphere's center
     * @param bZ the z coordinate of the second sphere's center
     * @param radiusSquaredB the square of the second sphere's radius
     * @return <code>true</code> if both spheres intersect
     */
    public static boolean testSphereSphere(
            double aX, double aY, double aZ, double radiusSquaredA,
            double bX, double bY, double bZ, double radiusSquaredB) {
        return IntersectionGend.testSphereSphere(aX, aY, aZ, radiusSquaredA, bX, bY, bZ, radiusSquaredB);
    }

    /**
     * Test two spheres for overlap using their squared radii. Tangency and containment both
     * count.
     * <p>
     * See <a href="http://gamedev.stackexchange.com/questions/75756/sphere-sphere-intersection-and-circle-sphere-intersection">Sphere-sphere intersection</a>.
     * <p>
     * Valid input: {@code radiusSquaredA} must not be negative; {@code radiusSquaredB} must not
     * be negative.
     *
     * @param centerA the first sphere's center
     * @param radiusSquaredA the square of the first sphere's radius
     * @param centerB the second sphere's center
     * @param radiusSquaredB the square of the second sphere's radius
     * @return <code>true</code> if both spheres intersect
     */
    public static boolean testSphereSphere(Double3R centerA, double radiusSquaredA, Double3R centerB, double radiusSquaredB) {
        double[] centerAData = ((Double3Impl) centerA).data;
        double[] centerBData = ((Double3Impl) centerB).data;
        return testSphereSphere(centerAData[0], centerAData[1], centerAData[2], radiusSquaredA, centerBData[0], centerBData[1], centerBData[2], radiusSquaredB);
    }

    /**
     * Compute the signed distance from the point to the plane {@code a*x + b*y + c*z + d = 0}.
     * <p>
     * Valid input: {@code (a, b, c)} must be non-zero.
     *
     * @param pointX the x coordinate of the point
     * @param pointY the y coordinate of the point
     * @param pointZ the z coordinate of the point
     * @param a the x coefficient in the plane equation
     * @param b the y coefficient in the plane equation
     * @param c the z coefficient in the plane equation
     * @param d the constant in the plane equation
     * @return the signed distance between the point and the plane
     */
    public static double distancePointPlane(double pointX, double pointY, double pointZ, double a, double b, double c, double d) {
        return IntersectionGend.distancePointPlane(pointX, pointY, pointZ, a, b, c, d);
    }

    /**
     * Compute the signed distance to the triangle's plane. The distance is positive when the
     * vertices appear counterclockwise from the query point.
     * <p>
     * Valid input: {@code (v0X, v0Y, v0Z)}, {@code (v1X, v1Y, v1Z)} and {@code (v2X, v2Y, v2Z)}
     * must not be collinear.
     *
     * @param pointX the x coordinate of the point
     * @param pointY the y coordinate of the point
     * @param pointZ the z coordinate of the point
     * @param v0X the x coordinate of the first vertex of the triangle
     * @param v0Y the y coordinate of the first vertex of the triangle
     * @param v0Z the z coordinate of the first vertex of the triangle
     * @param v1X the x coordinate of the second vertex of the triangle
     * @param v1Y the y coordinate of the second vertex of the triangle
     * @param v1Z the z coordinate of the second vertex of the triangle
     * @param v2X the x coordinate of the third vertex of the triangle
     * @param v2Y the y coordinate of the third vertex of the triangle
     * @param v2Z the z coordinate of the third vertex of the triangle
     * @return the signed distance between the point and the plane of the triangle
     */
    public static double distancePointPlane(double pointX, double pointY, double pointZ,
            double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z) {
        return IntersectionGend.distancePointPlane(pointX, pointY, pointZ,
                v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z);
    }

    /**
     * Find where the ray meets the front of the plane. Return {@code -1.0} if the ray is
     * parallel, points away or starts on the negative side of the plane.
     * <p>
     * See <a href="https://www.siggraph.org/education/materials/HyperGraph/raytrace/rayplane_intersection.htm">Ray-plane intersection</a>.
     * <p>
     * Valid input: {@code (dirX, dirY, dirZ)} must be non-zero;
     * {@code (normalX, normalY, normalZ)} must be non-zero; {@code epsilon} must not be negative.
     *
     * @param originX the x coordinate of the ray's origin
     * @param originY the y coordinate of the ray's origin
     * @param originZ the z coordinate of the ray's origin
     * @param dirX the x coordinate of the ray's direction
     * @param dirY the y coordinate of the ray's direction
     * @param dirZ the z coordinate of the ray's direction
     * @param pointX the x coordinate of a point on the plane
     * @param pointY the y coordinate of a point on the plane
     * @param pointZ the z coordinate of a point on the plane
     * @param normalX the x coordinate of the plane's normal
     * @param normalY the y coordinate of the plane's normal
     * @param normalZ the z coordinate of the plane's normal
     * @param epsilon the tolerance for treating the ray as parallel to the plane
     * @return the intersection parameter {@code t} in {@code origin + t * dir}, or
     *         {@code -1.0} on a miss
     */
    public static double intersectRayPlane(double originX, double originY, double originZ, double dirX, double dirY, double dirZ,
            double pointX, double pointY, double pointZ, double normalX, double normalY, double normalZ, double epsilon) {
        return IntersectionGend.intersectRayPlane(originX, originY, originZ, dirX, dirY, dirZ,
                pointX, pointY, pointZ, normalX, normalY, normalZ, epsilon);
    }

    /**
     * Find where the ray meets the front of the plane. Return {@code -1.0} if the ray is
     * parallel, points away or starts on the negative side of the plane.
     * <p>
     * See <a href="https://www.siggraph.org/education/materials/HyperGraph/raytrace/rayplane_intersection.htm">Ray-plane intersection</a>.
     * <p>
     * Valid input: {@code dir} must be non-zero; {@code normal} must be non-zero; {@code epsilon}
     * must not be negative.
     *
     * @param origin the ray's origin
     * @param dir the ray's direction
     * @param point a point on the plane
     * @param normal the plane's normal
     * @param epsilon the tolerance for treating the ray as parallel to the plane
     * @return the intersection parameter {@code t} in {@code origin + t * dir}, or
     *         {@code -1.0} on a miss
     */
    public static double intersectRayPlane(Double3R origin, Double3R dir, Double3R point, Double3R normal, double epsilon) {
        double[] originData = ((Double3Impl) origin).data;
        double[] dirData = ((Double3Impl) dir).data;
        double[] pointData = ((Double3Impl) point).data;
        double[] normalData = ((Double3Impl) normal).data;
        return intersectRayPlane(originData[0], originData[1], originData[2], dirData[0], dirData[1], dirData[2], pointData[0], pointData[1], pointData[2], normalData[0], normalData[1], normalData[2], epsilon);
    }


    /**
     * Find where the ray meets the front of the plane. Return {@code -1.0} if the ray is
     * parallel, points away or starts on the negative side of the plane.
     * <p>
     * See <a href="https://www.siggraph.org/education/materials/HyperGraph/raytrace/rayplane_intersection.htm">Ray-plane intersection</a>.
     * <p>
     * Valid input: {@code (dirX, dirY, dirZ)} must be non-zero; {@code (a, b, c)} must be
     * non-zero; {@code epsilon} must not be negative.
     *
     * @param originX the x coordinate of the ray's origin
     * @param originY the y coordinate of the ray's origin
     * @param originZ the z coordinate of the ray's origin
     * @param dirX the x coordinate of the ray's direction
     * @param dirY the y coordinate of the ray's direction
     * @param dirZ the z coordinate of the ray's direction
     * @param a the x coefficient in the plane equation
     * @param b the y coefficient in the plane equation
     * @param c the z coefficient in the plane equation
     * @param d the constant in the plane equation
     * @param epsilon the tolerance for treating the ray as parallel to the plane
     * @return the intersection parameter {@code t} in {@code origin + t * dir}, or
     *         {@code -1.0} on a miss
     */
    public static double intersectRayPlane(double originX, double originY, double originZ, double dirX, double dirY, double dirZ,
            double a, double b, double c, double d, double epsilon) {
        double denom = a * dirX + b * dirY + c * dirZ;
        // Front-facing only, like the point/normal sibling: the direction must run
        // against the plane's normal by more than epsilon. The old `denom < epsilon`
        // accepted the whole (near-)parallel band [-epsilon, epsilon) and returned
        // a huge or infinite t for it.
        if (denom < -epsilon) {
            double t = -(a * originX + b * originY + c * originZ + d) / denom;
            if (t >= 0.0)
                return t;
        }
        return -1.0;
    }

    /**
     * Test whether the axis-aligned box intersects the sphere.
     * <p>
     * See <a href="http://stackoverflow.com/questions/4578967/cube-sphere-intersection-test#answer-4579069">Testing a sphere against a box</a>.
     * <p>
     * Valid input: {@code (minX, minY, minZ)} must not exceed {@code (maxX, maxY, maxZ)} in any
     * component; {@code radiusSquared} must not be negative.
     *
     * @param minX the minimum x coordinate of the box
     * @param minY the minimum y coordinate of the box
     * @param minZ the minimum z coordinate of the box
     * @param maxX the maximum x coordinate of the box
     * @param maxY the maximum y coordinate of the box
     * @param maxZ the maximum z coordinate of the box
     * @param centerX the x coordinate of the sphere's center
     * @param centerY the y coordinate of the sphere's center
     * @param centerZ the z coordinate of the sphere's center
     * @param radiusSquared the square of the sphere's radius
     * @return <code>true</code> if the axis-aligned box intersects the sphere
     */
    public static boolean testAabbSphere(
            double minX, double minY, double minZ,
            double maxX, double maxY, double maxZ,
            double centerX, double centerY, double centerZ, double radiusSquared) {
        return IntersectionGend.testAabbSphere(minX, minY, minZ, maxX, maxY, maxZ, centerX, centerY, centerZ, radiusSquared);
    }

    /**
     * Test whether the axis-aligned box intersects the sphere.
     * <p>
     * See <a href="http://stackoverflow.com/questions/4578967/cube-sphere-intersection-test#answer-4579069">Testing a sphere against a box</a>.
     * <p>
     * Valid input: {@code min} must not exceed {@code max} in any component;
     * {@code radiusSquared} must not be negative.
     *
     * @param min the minimum corner of the axis-aligned box
     * @param max the maximum corner of the axis-aligned box
     * @param center the sphere's center
     * @param radiusSquared the square of the sphere's radius
     * @return <code>true</code> if the axis-aligned box intersects the sphere
     */
    public static boolean testAabbSphere(Double3R min, Double3R max, Double3R center, double radiusSquared) {
        double[] minData = ((Double3Impl) min).data;
        double[] maxData = ((Double3Impl) max).data;
        double[] centerData = ((Double3Impl) center).data;
        return testAabbSphere(minData[0], minData[1], minData[2], maxData[0], maxData[1], maxData[2], centerData[0], centerData[1], centerData[2], radiusSquared);
    }

    /**
     * Test whether the axis-aligned box intersects the sphere.
     * <p>
     * See <a href="http://stackoverflow.com/questions/4578967/cube-sphere-intersection-test#answer-4579069">Testing a sphere against a box</a>.
     * <p>
     * Valid input: the minimum corner of {@code aabb} must not exceed the maximum corner of
     * {@code aabb} in any component.
     *
     * @param aabb the AABB
     * @param sphere the sphere
     * @return <code>true</code> if the axis-aligned box intersects the sphere
     */
    public static boolean testAabbSphere(DoubleAABBR aabb, DoubleSphereR sphere) {
        double[] aabbData = ((DoubleAABBImpl) aabb).data;
        double[] sphereData = ((DoubleSphereImpl) sphere).data;
        return testAabbSphere(aabbData[0], aabbData[1], aabbData[2], aabbData[3], aabbData[4], aabbData[5], sphereData[0], sphereData[1], sphereData[2], sphereData[3]*sphereData[3]);
    }

    /**
     * Find the point on the plane closest to the query point.
     * <p>
     * Valid input: {@code (nX, nY, nZ)} must have unit length.
     *
     * @param aX the x coordinate of one point on the plane
     * @param aY the y coordinate of one point on the plane
     * @param aZ the z coordinate of one point on the plane
     * @param nX the x coordinate of the unit normal of the plane
     * @param nY the y coordinate of the unit normal of the plane
     * @param nZ the z coordinate of the unit normal of the plane
     * @param pX the x coordinate of the point
     * @param pY the y coordinate of the point
     * @param pZ the z coordinate of the point
     * @param result the destination
     * @return result
     */
    public static Double3 findClosestPointOnPlane(double aX, double aY, double aZ, double nX, double nY, double nZ, double pX, double pY, double pZ, @Mutated Double3 result) {
        return IntersectionGend.findClosestPointOnPlane(aX, aY, aZ, nX, nY, nZ, pX, pY, pZ, result);
    }

    /**
     * Find the point on the segment closest to the query point.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param aX the x coordinate of the first endpoint of the line segment
     * @param aY the y coordinate of the first endpoint of the line segment
     * @param aZ the z coordinate of the first endpoint of the line segment
     * @param bX the x coordinate of the second endpoint of the line segment
     * @param bY the y coordinate of the second endpoint of the line segment
     * @param bZ the z coordinate of the second endpoint of the line segment
     * @param pX the x coordinate of the point
     * @param pY the y coordinate of the point
     * @param pZ the z coordinate of the point
     * @param result the destination
     * @return result
     */
    public static Double3 findClosestPointOnLineSegment(double aX, double aY, double aZ, double bX, double bY, double bZ, double pX, double pY, double pZ, @Mutated Double3 result) {
        return IntersectionGend.findClosestPointOnLineSegment(aX, aY, aZ, bX, bY, bZ, pX, pY, pZ, result);
    }

    /**
     * Find the closest points on two segments and return their squared distance. Store the point
     * on the first segment in {@code resultA} and the second in {@code resultB}.
     * <p>
     * See <i>Real-Time Collision Detection</i>, chapter 5.1.9 "Closest Points of Two Line
     * Segments".
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param a0X the x coordinate of the first segment's first endpoint
     * @param a0Y the y coordinate of the first segment's first endpoint
     * @param a0Z the z coordinate of the first segment's first endpoint
     * @param a1X the x coordinate of the first segment's second endpoint
     * @param a1Y the y coordinate of the first segment's second endpoint
     * @param a1Z the z coordinate of the first segment's second endpoint
     * @param b0X the x coordinate of the second segment's first endpoint
     * @param b0Y the y coordinate of the second segment's first endpoint
     * @param b0Z the z coordinate of the second segment's first endpoint
     * @param b1X the x coordinate of the second segment's second endpoint
     * @param b1Y the y coordinate of the second segment's second endpoint
     * @param b1Z the z coordinate of the second segment's second endpoint
     * @param resultA receives the point on the first segment
     * @param resultB receives the point on the second segment
     * @return the squared distance between the two closest points
     */
    public static double findClosestPointsLineSegments(
            double a0X, double a0Y, double a0Z, double a1X, double a1Y, double a1Z,
            double b0X, double b0Y, double b0Z, double b1X, double b1Y, double b1Z,
            @Mutated Double3 resultA, @Mutated Double3 resultB) {
                double[] resultAData = ((Double3Impl) resultA).data;
                double[] resultBData = ((Double3Impl) resultB).data;
        double d1x = a1X - a0X, d1y = a1Y - a0Y, d1z = a1Z - a0Z;
        double d2x = b1X - b0X, d2y = b1Y - b0Y, d2z = b1Z - b0Z;
        double rX = a0X - b0X, rY = a0Y - b0Y, rZ = a0Z - b0Z;
        double a = d1x * d1x + d1y * d1y + d1z * d1z;
        double e = d2x * d2x + d2y * d2y + d2z * d2z;
        double f = d2x * rX + d2y * rY + d2z * rZ;
        // Only a segment of exactly zero length is a point: the divisions by a and e
        // below are clamped to [0, 1], so however short a segment is, its closest
        // point stays on it. A threshold relative to the longer segment (1e-5 of its
        // length) moved the closest point by up to the whole short segment - 1.005
        // instead of 0.1 for a unit segment beside one 120000 long.
        double s, t;
        if (a == 0 && e == 0) {
            // Both segments degenerate into points
            resultA.set(a0X, a0Y, a0Z);
            resultB.set(b0X, b0Y, b0Z);
            return rX * rX + rY * rY + rZ * rZ;
        }
        if (a == 0) {
            // First segment degenerates into a point
            s = 0.0;
            t = f / e;
            t = Math.min(Math.max(t, 0.0), 1.0);
        } else {
            double c = d1x * rX + d1y * rY + d1z * rZ;
            if (e == 0) {
                // Second segment degenerates into a point
                t = 0.0;
                s = Math.min(Math.max(-c / a, 0.0), 1.0);
            } else {
                // The general nondegenerate case starts here
                double b = d1x * d2x + d1y * d2y + d1z * d2z;
                // a*e - b*b loses the whole denominator for nearly parallel lines.
                // With n = d1 x d2, the same ratio is ((d2 x r) . n) / (n . n).
                double nx = det2(d1y, d1z, d2y, d2z);
                double ny = det2(d1z, d1x, d2z, d2x);
                double nz = det2(d1x, d1y, d2x, d2y);
                double denom = nx * nx + ny * ny + nz * nz;
                if (denom != 0.0) {
                    double mx = det2(d2y, d2z, rY, rZ);
                    double my = det2(d2z, d2x, rZ, rX);
                    double mz = det2(d2x, d2y, rX, rY);
                    s = Math.min(Math.max((mx * nx + my * ny + mz * nz) / denom, 0.0), 1.0);
                } else
                    s = 0.0;
                // Compute point on L2 closest to S1(s) using
                // t = Dot((P1 + D1*s) - P2,D2) / Dot(D2,D2) = (b*s + f) / e
                t = (b * s + f) / e;
                // If t in [0,1] done. Else clamp t, recompute s for the new value
                // of t using s = Dot((P2 + D2*t) - P1,D1) / Dot(D1,D1)= (t*b - c) / a
                // and clamp s to [0, 1]
                if (t < 0.0) {
                    t = 0.0;
                    s = Math.min(Math.max(-c / a, 0.0), 1.0);
                } else if (t > 1.0) {
                    t = 1.0;
                    s = Math.min(Math.max((b - c) / a, 0.0), 1.0);
                }
            }
        }
        resultA.set(a0X + d1x * s, a0Y + d1y * s, a0Z + d1z * s);
        resultB.set(b0X + d2x * t, b0Y + d2y * t, b0Z + d2z * t);
        double dX = resultAData[0] - resultBData[0], dY = resultAData[1] - resultBData[1], dZ = resultAData[2] - resultBData[2];
        return dX*dX + dY*dY + dZ*dZ;
    }

    // Kahan's determinant. Subtract the rounding error of b*c too so that
    // parallel directions give zero with and without fused multiply-add.
    private static double det2(double a, double b, double c, double d) {
        double bc = b * c;
        return Math.fma(a, d, -bc) - Math.fma(b, c, -bc);
    }

    /**
     * Find the closest points on a line segment and a triangle.
     * <p>
     * See <i>Real-Time Collision Detection</i>, chapter 5.1.10 "Closest Points of a Line Segment
     * and a Triangle".
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param aX the x coordinate of the first endpoint
     * @param aY the y coordinate of the first endpoint
     * @param aZ the z coordinate of the first endpoint
     * @param bX the x coordinate of the second endpoint
     * @param bY the y coordinate of the second endpoint
     * @param bZ the z coordinate of the second endpoint
     * @param v0X the x coordinate of the triangle's first vertex
     * @param v0Y the y coordinate of the triangle's first vertex
     * @param v0Z the z coordinate of the triangle's first vertex
     * @param v1X the x coordinate of the triangle's second vertex
     * @param v1Y the y coordinate of the triangle's second vertex
     * @param v1Z the z coordinate of the triangle's second vertex
     * @param v2X the x coordinate of the triangle's third vertex
     * @param v2Y the y coordinate of the triangle's third vertex
     * @param v2Z the z coordinate of the triangle's third vertex
     * @param lineSegmentResult receives the closest point on the line segment
     * @param triangleResult receives the closest point on the triangle
     * @return the squared distance of the closest points
     */
    public static double findClosestPointsLineSegmentTriangle(
            double aX, double aY, double aZ, double bX, double bY, double bZ,
            double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z,
            @Mutated Double3 lineSegmentResult, @Mutated Double3 triangleResult) {
        return findClosestPointsLineSegmentTriangle(aX, aY, aZ, bX, bY, bZ, v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, lineSegmentResult, triangleResult, 1E-9);
    }

    /**
     * Find the closest points on a line segment and a triangle.
     * <p>
     * See <i>Real-Time Collision Detection</i>, chapter 5.1.10 "Closest Points of a Line Segment
     * and a Triangle".
     * <p>
     * Valid input: the package defaults apply; {@code epsilon} must not be
     * negative.
     *
     * @param aX the x coordinate of the first endpoint
     * @param aY the y coordinate of the first endpoint
     * @param aZ the z coordinate of the first endpoint
     * @param bX the x coordinate of the second endpoint
     * @param bY the y coordinate of the second endpoint
     * @param bZ the z coordinate of the second endpoint
     * @param v0X the x coordinate of the triangle's first vertex
     * @param v0Y the y coordinate of the triangle's first vertex
     * @param v0Z the z coordinate of the triangle's first vertex
     * @param v1X the x coordinate of the triangle's second vertex
     * @param v1Y the y coordinate of the triangle's second vertex
     * @param v1Z the z coordinate of the triangle's second vertex
     * @param v2X the x coordinate of the triangle's third vertex
     * @param v2Y the y coordinate of the triangle's third vertex
     * @param v2Z the z coordinate of the triangle's third vertex
     * @param lineSegmentResult receives the closest point on the line segment
     * @param triangleResult receives the closest point on the triangle
     * @param epsilon the relative tolerance for parallel segments. The test compares the
     *         Möller–Trumbore determinant with {@code epsilon} times
     *         {@code |b - a| |v1 - v0| |v2 - v0|}. The default is {@code 1e-9}
     * @return the squared distance of the closest points
     */
    public static double findClosestPointsLineSegmentTriangle(
            double aX, double aY, double aZ, double bX, double bY, double bZ,
            double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z,
            @Mutated Double3 lineSegmentResult, @Mutated Double3 triangleResult, double epsilon) {
                double[] lineSegmentResultData = ((Double3Impl) lineSegmentResult).data;
                double[] triangleResultData = ((Double3Impl) triangleResult).data;
        double min, d;
        double minlsX, minlsY, minlsZ, mintX, mintY, mintZ;
        // The segment may pass straight THROUGH the triangle, in which case the
        // distance is zero and both closest points are the crossing point. None
        // of the candidates below can see that: the three edge tests measure to
        // the boundary, and the two endpoint tests only fire when an endpoint
        // projects inside the face. With the segment crossing the interior and
        // both endpoints projecting outside, every candidate is strictly
        // positive and the smallest of them would be returned instead of 0.
        double dirX = bX - aX, dirY = bY - aY, dirZ = bZ - aZ;
        // The Moller-Trumbore determinant scales with |dir|*|v1-v0|*|v2-v0|, so the
        // parallel-ray epsilon must scale the same way: with a fixed 1E-6 a
        // millimetre-sized segment and triangle (determinant ~1e-9) always counted
        // as parallel and the crossing was never seen.
        double e1X = v1X - v0X, e1Y = v1Y - v0Y, e1Z = v1Z - v0Z;
        double e2X = v2X - v0X, e2Y = v2Y - v0Y, e2Z = v2Z - v0Z;
        double detScale = Math.sqrt(dirX * dirX + dirY * dirY + dirZ * dirZ)
                * Math.sqrt(e1X * e1X + e1Y * e1Y + e1Z * e1Z)
                * Math.sqrt(e2X * e2X + e2Y * e2Y + e2Z * e2Z);
        double tHit = intersectRayTriangle(aX, aY, aZ, dirX, dirY, dirZ,
                v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, epsilon * detScale);
        if (tHit >= 0.0 && tHit <= 1.0) {
            double hX = aX + tHit * dirX, hY = aY + tHit * dirY, hZ = aZ + tHit * dirZ;
            lineSegmentResult.set(hX, hY, hZ);
            triangleResult.set(hX, hY, hZ);
            return 0.0;
        }
        // AB -> V0V1
        d = findClosestPointsLineSegments(aX, aY, aZ, bX, bY, bZ, v0X, v0Y, v0Z, v1X, v1Y, v1Z, lineSegmentResult, triangleResult);
        min = d;
        minlsX = lineSegmentResultData[0]; minlsY = lineSegmentResultData[1]; minlsZ = lineSegmentResultData[2];
        mintX = triangleResultData[0]; mintY = triangleResultData[1]; mintZ = triangleResultData[2];
        // AB -> V1V2
        d = findClosestPointsLineSegments(aX, aY, aZ, bX, bY, bZ, v1X, v1Y, v1Z, v2X, v2Y, v2Z, lineSegmentResult, triangleResult);
        if (d < min) {
            min = d;
            minlsX = lineSegmentResultData[0]; minlsY = lineSegmentResultData[1]; minlsZ = lineSegmentResultData[2];
            mintX = triangleResultData[0]; mintY = triangleResultData[1]; mintZ = triangleResultData[2];
        }
        // AB -> V2V0
        d = findClosestPointsLineSegments(aX, aY, aZ, bX, bY, bZ, v2X, v2Y, v2Z, v0X, v0Y, v0Z, lineSegmentResult, triangleResult);
        if (d < min) {
            min = d;
            minlsX = lineSegmentResultData[0]; minlsY = lineSegmentResultData[1]; minlsZ = lineSegmentResultData[2];
            mintX = triangleResultData[0]; mintY = triangleResultData[1]; mintZ = triangleResultData[2];
        }
        // segment endpoint A and plane of triangle (when A projects inside V0V1V2)
        boolean computed = false;
        double a = Double.NaN, b = Double.NaN, c = Double.NaN, nd = Double.NaN;
        if (testPointInTriangle(aX, aY, aZ, v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z)) {
            double v1Y0Y = v1Y - v0Y;
            double v2Z0Z = v2Z - v0Z;
            double v2Y0Y = v2Y - v0Y;
            double v1Z0Z = v1Z - v0Z;
            double v2X0X = v2X - v0X;
            double v1X0X = v1X - v0X;
            a = v1Y0Y * v2Z0Z - v2Y0Y * v1Z0Z;
            b = v1Z0Z * v2X0X - v2Z0Z * v1X0X;
            c = v1X0X * v2Y0Y - v2X0X * v1Y0Y;
            computed = true;
            double invLen = (1.0 / Math.sqrt(a*a + b*b + c*c));
            a *= invLen; b *= invLen; c *= invLen;
            nd = -(a * v0X + b * v0Y + c * v0Z);
            d = (a * aX + b * aY + c * aZ + nd);
            double l = d;
            d *= d;
            if (d < min) {
                min = d;
                minlsX = aX; minlsY = aY; minlsZ = aZ;
                mintX = aX - a*l; mintY = aY - b*l; mintZ = aZ - c*l;
            }
        }
        // segment endpoint B and plane of triangle (when B projects inside V0V1V2)
        if (testPointInTriangle(bX, bY, bZ, v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z)) {
            if (!computed) {
                double v1Y0Y = v1Y - v0Y;
                double v2Z0Z = v2Z - v0Z;
                double v2Y0Y = v2Y - v0Y;
                double v1Z0Z = v1Z - v0Z;
                double v2X0X = v2X - v0X;
                double v1X0X = v1X - v0X;
                a = v1Y0Y * v2Z0Z - v2Y0Y * v1Z0Z;
                b = v1Z0Z * v2X0X - v2Z0Z * v1X0X;
                c = v1X0X * v2Y0Y - v2X0X * v1Y0Y;
                double invLen = (1.0 / Math.sqrt(a*a + b*b + c*c));
                a *= invLen; b *= invLen; c *= invLen;
                nd = -(a * v0X + b * v0Y + c * v0Z);
            }
            d = (a * bX + b * bY + c * bZ + nd);
            double l = d;
            d *= d;
            if (d < min) {
                min = d;
                minlsX = bX; minlsY = bY; minlsZ = bZ;
                mintX = bX - a*l; mintY = bY - b*l; mintZ = bZ - c*l;
            }
        }
        lineSegmentResult.set(minlsX, minlsY, minlsZ);
        triangleResult.set(mintX, mintY, mintZ);
        return min;
    }

    /**
     * Store the closest point on the triangle in {@code result}. The return value identifies the
     * vertex, edge or face that contains it.
     * <p>
     * See <i>Real-Time Collision Detection</i>, chapter 5.1.5 "Closest Point on Triangle to
     * Point".
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param v0X the x coordinate of the first vertex of the triangle
     * @param v0Y the y coordinate of the first vertex of the triangle
     * @param v0Z the z coordinate of the first vertex of the triangle
     * @param v1X the x coordinate of the second vertex of the triangle
     * @param v1Y the y coordinate of the second vertex of the triangle
     * @param v1Z the z coordinate of the second vertex of the triangle
     * @param v2X the x coordinate of the third vertex of the triangle
     * @param v2Y the y coordinate of the third vertex of the triangle
     * @param v2Z the z coordinate of the third vertex of the triangle
     * @param pX the x coordinate of the point
     * @param pY the y coordinate of the point
     * @param pZ the z coordinate of the point
     * @param result receives the closest point
     * @return one of {@link #POINT_ON_TRIANGLE_VERTEX_0},
     *         {@link #POINT_ON_TRIANGLE_VERTEX_1}, {@link #POINT_ON_TRIANGLE_VERTEX_2},
     *         {@link #POINT_ON_TRIANGLE_EDGE_01}, {@link #POINT_ON_TRIANGLE_EDGE_12},
     *         {@link #POINT_ON_TRIANGLE_EDGE_20} or {@link #POINT_ON_TRIANGLE_FACE}
     */
    public static int findClosestPointOnTriangle(
            double v0X, double v0Y, double v0Z,
            double v1X, double v1Y, double v1Z,
            double v2X, double v2Y, double v2Z,
            double pX, double pY, double pZ,
            @Mutated Double3 result) {
        return IntersectionGend.findClosestPointOnTriangle(v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, pX, pY, pZ, result);
    }

    /**
     * Store the closest point on the triangle in {@code result}. The return value identifies the
     * vertex, edge or face that contains it.
     * <p>
     * See <i>Real-Time Collision Detection</i>, chapter 5.1.5 "Closest Point on Triangle to
     * Point".
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param v0 the first vertex of the triangle
     * @param v1 the second vertex of the triangle
     * @param v2 the third vertex of the triangle
     * @param p the point
     * @param result receives the closest point
     * @return one of {@link #POINT_ON_TRIANGLE_VERTEX_0},
     *         {@link #POINT_ON_TRIANGLE_VERTEX_1}, {@link #POINT_ON_TRIANGLE_VERTEX_2},
     *         {@link #POINT_ON_TRIANGLE_EDGE_01}, {@link #POINT_ON_TRIANGLE_EDGE_12},
     *         {@link #POINT_ON_TRIANGLE_EDGE_20} or {@link #POINT_ON_TRIANGLE_FACE}
     */
    public static int findClosestPointOnTriangle(Double3R v0, Double3R v1, Double3R v2, Double3R p, @Mutated Double3 result) {
        double[] v0Data = ((Double3Impl) v0).data;
        double[] v1Data = ((Double3Impl) v1).data;
        double[] v2Data = ((Double3Impl) v2).data;
        double[] pData = ((Double3Impl) p).data;
        return findClosestPointOnTriangle(v0Data[0], v0Data[1], v0Data[2], v1Data[0], v1Data[1], v1Data[2], v2Data[0], v2Data[1], v2Data[2], pData[0], pData[1], pData[2], result);
    }

    /**
     * Find the closest point on the rectangle defined by three corners and store it in
     * {@code res}.
     * <p>
     * See <i>Real-Time Collision Detection</i>, chapter 5.1.4.2 "Closest Point on 3D Rectangle to
     * Point".
     * <p>
     * Valid input: the edges from {@code (aX, aY, aZ)} to {@code (bX, bY, bZ)} and to
     * {@code (cX, cY, cZ)} must be perpendicular.
     *
     * @param aX the x coordinate of the first corner point of the rectangle
     * @param aY the y coordinate of the first corner point of the rectangle
     * @param aZ the z coordinate of the first corner point of the rectangle
     * @param bX the x coordinate of the second corner point of the rectangle
     * @param bY the y coordinate of the second corner point of the rectangle
     * @param bZ the z coordinate of the second corner point of the rectangle
     * @param cX the x coordinate of the third corner point of the rectangle
     * @param cY the y coordinate of the third corner point of the rectangle
     * @param cZ the z coordinate of the third corner point of the rectangle
     * @param pX the x coordinate of the point
     * @param pY the y coordinate of the point
     * @param pZ the z coordinate of the point
     * @param res the destination
     * @return res
     */
    public static Double3 findClosestPointOnRectangle(
            double aX, double aY, double aZ,
            double bX, double bY, double bZ,
            double cX, double cY, double cZ,
            double pX, double pY, double pZ, @Mutated Double3 res) {
        return IntersectionGend.findClosestPointOnRectangle(aX, aY, aZ, bX, bY, bZ, cX, cY, cZ, pX, pY, pZ, res);
    }

    /**
     * Find the first contact between a moving sphere and either side of the triangle before
     * {@code maxT}. Vertex winding does not matter.
     * <p>
     * If the sphere already touches the triangle, report time zero regardless of its direction.
     * Use the closest point on the triangle and return the code for its face, edge or vertex.
     * <p>
     * Otherwise, if {@code |velocity · normal| < epsilon} for the unit normal, report a miss. The
     * sweep skips edge and vertex tests for motion nearly parallel to the plane, even if the
     * sphere would touch one of them.
     * <p>
     * See <a href="http://www.peroxide.dk/papers/collision/collision.pdf">Improved Collision detection and Response</a>.
     * <p>
     * Valid input: {@code radius} must not be negative; {@code epsilon} must not be negative.
     *
     * @param centerX the x coordinate of the sphere's center
     * @param centerY the y coordinate of the sphere's center
     * @param centerZ the z coordinate of the sphere's center
     * @param radius the radius of the sphere
     * @param velX the x component of the sphere's velocity
     * @param velY the y component of the sphere's velocity
     * @param velZ the z component of the sphere's velocity
     * @param v0X the x coordinate of the first triangle vertex
     * @param v0Y the y coordinate of the first triangle vertex
     * @param v0Z the z coordinate of the first triangle vertex
     * @param v1X the x coordinate of the second triangle vertex
     * @param v1Y the y coordinate of the second triangle vertex
     * @param v1Z the z coordinate of the second triangle vertex
     * @param v2X the x coordinate of the third triangle vertex
     * @param v2Y the y coordinate of the third triangle vertex
     * @param v2Z the z coordinate of the third triangle vertex
     * @param epsilon the tolerance for spheres moving nearly parallel to the triangle
     * @param maxT the maximum intersection time
     * @param pointAndTime receives the contact point in {@code (x, y, z)} and the time in
     *         {@code w} on a hit
     * @return {@code 0} on a miss. Otherwise, the code identifies the point of contact on
     *         the face ({@link #POINT_ON_TRIANGLE_FACE}), a vertex
     *         ({@link #POINT_ON_TRIANGLE_VERTEX_0}, {@link #POINT_ON_TRIANGLE_VERTEX_1} or
     *         {@link #POINT_ON_TRIANGLE_VERTEX_2}) or an edge ({@link #POINT_ON_TRIANGLE_EDGE_01},
     *         {@link #POINT_ON_TRIANGLE_EDGE_12} or {@link #POINT_ON_TRIANGLE_EDGE_20})
     */
    public static int intersectSweptSphereTriangle(
            double centerX, double centerY, double centerZ, double radius, double velX, double velY, double velZ,
            double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z,
            double epsilon, double maxT, @Mutated Double4 pointAndTime) {
        if (maxT <= 0.0)
            return 0;
        double v10X = v1X - v0X;
        double v10Y = v1Y - v0Y;
        double v10Z = v1Z - v0Z;
        double v20X = v2X - v0X;
        double v20Y = v2Y - v0Y;
        double v20Z = v2Z - v0Z;
        // build triangle plane
        double a = v10Y * v20Z - v20Y * v10Z;
        double b = v10Z * v20X - v20Z * v10X;
        double c = v10X * v20Y - v20X * v10Y;
        double d = -(a * v0X + b * v0Y + c * v0Z);
        double invLen = (1.0 / Math.sqrt(a * a + b * b + c * c));
        double signedDist = (a * centerX + b * centerY + c * centerZ + d) * invLen;
        // A sphere that already touches the triangle at t = 0 collides at t = 0, at the
        // triangle's closest point - whichever way it moves. The sweeps below assume a sphere
        // that starts clear of the triangle: for one that overlaps it they found no face
        // contact (the plane is entered before t = 0) and, for a vertex or an edge, the time
        // the contact ENDS (the lowest positive root of an already negative distance). Only a
        // sphere reaching the plane can touch the triangle, which keeps this off the common path.
        // (Written as !(> radius): a zero-area triangle has no plane, signedDist is NaN, and the
        // closest-point test below is then the only check that can see the overlap.)
        if (!(Math.abs(signedDist) > radius)) {
            Double3 closest = Joml.double3();
            int feature = findClosestPointOnTriangle(v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z,
                    centerX, centerY, centerZ, closest);
            double dx = ((Double3Impl) closest).data[0] - centerX, dy = ((Double3Impl) closest).data[1] - centerY, dz = ((Double3Impl) closest).data[2] - centerZ;
            if (dx * dx + dy * dy + dz * dz <= radius * radius) {
                pointAndTime.set(((Double3Impl) closest).data[0], ((Double3Impl) closest).data[1], ((Double3Impl) closest).data[2], 0.0);
                return feature;
            }
        }
        double dot = (a * velX + b * velY + c * velZ) * invLen;
        if (dot < epsilon && dot > -epsilon)
            return 0;
        double pt0 = (radius - signedDist) / dot;
        double pt1 = (-radius - signedDist) / dot;
        // The sphere overlaps the triangle's plane exactly while t lies between
        // pt0 and pt1 (which is the earlier of the two depends on the sign of
        // `dot`), so no contact of any kind - face, edge or vertex - can occur
        // outside that window. A window entirely outside [0, maxT) means no
        // collision. The `tExit < 0` half also stops the face branch below from
        // reporting a collision that has already happened: without it, a sphere
        // receding from a triangle behind it returned POINT_ON_TRIANGLE_FACE at
        // a negative time.
        double tEnter = Math.min(pt0, pt1), tExit = Math.max(pt0, pt1);
        if (tEnter >= maxT || tExit < 0.0)
            return 0;
        // The plane is reached first by the point of the sphere that faces it:
        // centre - radius*n when the centre is on the normal's side, centre +
        // radius*n when it is behind. That point meets the plane at tEnter, the
        // earlier of pt0/pt1, whichever side the sphere comes from - the old
        // `pt0` was that moment only for a sphere in front of the triangle; from
        // behind it named the exit of the trailing point, so a back-side
        // approach missed the face and fell through to a later edge contact.
        double lead = signedDist >= 0.0 ? -radius : radius;
        double p0X = centerX + lead * a * invLen + velX * tEnter;
        double p0Y = centerY + lead * b * invLen + velY * tEnter;
        double p0Z = centerZ + lead * c * invLen + velZ * tEnter;
        // tEnter is a candidate only while it is inside the requested time window
        // (a sphere overlapping the plane but not the triangle has tEnter < 0: it can only
        // reach the triangle through an edge or a vertex).
        boolean insideTriangle = tEnter >= 0.0
                && testPointInTriangle(p0X, p0Y, p0Z, v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z);
        if (insideTriangle) {
            pointAndTime.set(p0X, p0Y, p0Z, tEnter);
            // testPointInTriangle includes the boundary. Classify it just
            // as for a sphere already touching the triangle at time zero.
            return findClosestPointOnTriangle(v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z,
                    p0X, p0Y, p0Z, Joml.double3());
        }
        int isect = 0;
        double t0 = maxT;
        double A = velX * velX + velY * velY + velZ * velZ;
        double radius2 = radius * radius;
        // test against v0
        double centerV0X = centerX - v0X;
        double centerV0Y = centerY - v0Y;
        double centerV0Z = centerZ - v0Z;
        double B0 = 2.0 * (velX * centerV0X + velY * centerV0Y + velZ * centerV0Z);
        double C0 = centerV0X * centerV0X + centerV0Y * centerV0Y + centerV0Z * centerV0Z - radius2;
        double root0 = computeLowestRoot(A, B0, C0, t0);
        if (root0 < t0) {
            pointAndTime.set(v0X, v0Y, v0Z, root0);
            t0 = root0;
            isect = POINT_ON_TRIANGLE_VERTEX_0;
        }
        // test against v1
        double centerV1X = centerX - v1X;
        double centerV1Y = centerY - v1Y;
        double centerV1Z = centerZ - v1Z;
        double centerV1Len = centerV1X * centerV1X + centerV1Y * centerV1Y + centerV1Z * centerV1Z;
        double B1 = 2.0 * (velX * centerV1X + velY * centerV1Y + velZ * centerV1Z);
        double C1 = centerV1Len - radius2;
        double root1 = computeLowestRoot(A, B1, C1, t0);
        if (root1 < t0) {
            pointAndTime.set(v1X, v1Y, v1Z, root1);
            t0 = root1;
            isect = POINT_ON_TRIANGLE_VERTEX_1;
        }
        // test against v2
        double centerV2X = centerX - v2X;
        double centerV2Y = centerY - v2Y;
        double centerV2Z = centerZ - v2Z;
        double B2 = 2.0 * (velX * centerV2X + velY * centerV2Y + velZ * centerV2Z);
        double C2 = centerV2X * centerV2X + centerV2Y * centerV2Y + centerV2Z * centerV2Z - radius2;
        double root2 = computeLowestRoot(A, B2, C2, t0);
        if (root2 < t0) {
            pointAndTime.set(v2X, v2Y, v2Z, root2);
            t0 = root2;
            isect = POINT_ON_TRIANGLE_VERTEX_2;
        }
        double velLen = velX * velX + velY * velY + velZ * velZ;
        // The edge sweeps. Each solves the quadratic of the sphere's centre reaching distance radius
        // from the edge's line, divided through by the edge's squared length: its coefficients are
        // then of degree 2 in the scene's scale like the vertex sweeps', not 4 - multiplied out they
        // gave computeLowestRoot a discriminant of degree 8, which overflowed in float from
        // coordinates of about 1e4 on (an edge contact came out as no collision) and underflowed
        // to roots that are not there at tiny scales. The division is the one f needed anyway.
        // test against edge10
        double len10 = v10X * v10X + v10Y * v10Y + v10Z * v10Z;
        double baseTo0Len = centerV0X * centerV0X + centerV0Y * centerV0Y + centerV0Z * centerV0Z;
        double v10Vel = (v10X * velX + v10Y * velY + v10Z * velZ);
        double inv10 = 1.0 / len10;
        double v10VelN = v10Vel * inv10;
        double A10 = v10Vel * v10VelN - velLen;
        double v10BaseTo0 = v10X * -centerV0X + v10Y * -centerV0Y + v10Z * -centerV0Z;
        double velBaseTo0 = velX * -centerV0X + velY * -centerV0Y + velZ * -centerV0Z;
        double v10BaseTo0N = v10BaseTo0 * inv10;
        double B10 = 2 * (velBaseTo0 - v10Vel * v10BaseTo0N);
        double C10 = (radius2 - baseTo0Len) + v10BaseTo0 * v10BaseTo0N;
        double root10 = computeLowestRoot(A10, B10, C10, t0);
        double f10 = v10VelN * root10 - v10BaseTo0N;
        if (f10 >= 0.0 && f10 <= 1.0 && root10 < t0) {
            pointAndTime.set(v0X + f10 * v10X, v0Y + f10 * v10Y, v0Z + f10 * v10Z, root10);
            t0 = root10;
            isect = POINT_ON_TRIANGLE_EDGE_01;
        }
        // test against edge20
        double len20 = v20X * v20X + v20Y * v20Y + v20Z * v20Z;
        double v20Vel = (v20X * velX + v20Y * velY + v20Z * velZ);
        double inv20 = 1.0 / len20;
        double v20VelN = v20Vel * inv20;
        double A20 = v20Vel * v20VelN - velLen;
        double v20BaseTo0 = v20X * -centerV0X + v20Y * -centerV0Y + v20Z * -centerV0Z;
        double v20BaseTo0N = v20BaseTo0 * inv20;
        double B20 = 2 * (velBaseTo0 - v20Vel * v20BaseTo0N);
        double C20 = (radius2 - baseTo0Len) + v20BaseTo0 * v20BaseTo0N;
        double root20 = computeLowestRoot(A20, B20, C20, t0);
        double f20 = v20VelN * root20 - v20BaseTo0N;
        if (f20 >= 0.0 && f20 <= 1.0 && root20 < t0) {
            pointAndTime.set(v0X + f20 * v20X, v0Y + f20 * v20Y, v0Z + f20 * v20Z, root20);
            t0 = root20;
            isect = POINT_ON_TRIANGLE_EDGE_20;
        }
        // test against edge21
        double v21X = v2X - v1X;
        double v21Y = v2Y - v1Y;
        double v21Z = v2Z - v1Z;
        double len21 = v21X * v21X + v21Y * v21Y + v21Z * v21Z;
        double baseTo1Len = centerV1Len;
        double v21Vel = (v21X * velX + v21Y * velY + v21Z * velZ);
        double inv21 = 1.0 / len21;
        double v21VelN = v21Vel * inv21;
        double A21 = v21Vel * v21VelN - velLen;
        double v21BaseTo1 = v21X * -centerV1X + v21Y * -centerV1Y + v21Z * -centerV1Z;
        double velBaseTo1 = velX * -centerV1X + velY * -centerV1Y + velZ * -centerV1Z;
        double v21BaseTo1N = v21BaseTo1 * inv21;
        double B21 = 2 * (velBaseTo1 - v21Vel * v21BaseTo1N);
        double C21 = (radius2 - baseTo1Len) + v21BaseTo1 * v21BaseTo1N;
        double root21 = computeLowestRoot(A21, B21, C21, t0);
        double f21 = v21VelN * root21 - v21BaseTo1N;
        if (f21 >= 0.0 && f21 <= 1.0 && root21 < t0) {
            pointAndTime.set(v1X + f21 * v21X, v1Y + f21 * v21Y, v1Z + f21 * v21Z, root21);
            t0 = root21;
            isect = POINT_ON_TRIANGLE_EDGE_12;
        }
        return isect;
    }

    /**
     * Find the smallest root of {@code a*x*x + b*x + c = 0} in the open interval
     * {@code (0, maxR)}. Return positive infinity if neither root qualifies. For a linear
     * equation, use {@code -c / b}.
     * <p>
     * To preserve precision near zero, compute {@code q = -(b + sign(b)*sqrt(b*b - 4*a*c)) / 2}
     * and use {@code q / a} and {@code c / q} as the roots. {@link #intersectSweptSphereTriangle}
     * uses this calculation for edge and vertex contacts.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param a the quadratic factor
     * @param b the linear factor
     * @param c the constant
     * @param maxR the exclusive upper bound for the root
     * @return the smallest root in the open interval {@code (0, maxR)}, or positive
     *         infinity if neither root qualifies
     */
    public static double computeLowestRoot(double a, double b, double c, double maxR) {
        return IntersectionGend.computeLowestRoot(a, b, c, maxR);
    }

    /**
     * Test whether the projection of the point onto the triangle's plane lies inside the
     * triangle.
     * <p>
     * See <a href="http://www.peroxide.dk/papers/collision/collision.pdf">Improved Collision detection and Response</a>.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param pX the x coordinate of the point to test
     * @param pY the y coordinate of the point to test
     * @param pZ the z coordinate of the point to test
     * @param v0X the x coordinate of the first vertex
     * @param v0Y the y coordinate of the first vertex
     * @param v0Z the z coordinate of the first vertex
     * @param v1X the x coordinate of the second vertex
     * @param v1Y the y coordinate of the second vertex
     * @param v1Z the z coordinate of the second vertex
     * @param v2X the x coordinate of the third vertex
     * @param v2Y the y coordinate of the third vertex
     * @param v2Z the z coordinate of the third vertex
     * @return <code>true</code> if the projection of the point lies inside the triangle
     */
    public static boolean testPointInTriangle(double pX, double pY, double pZ, double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z) {
        return IntersectionGend.testPointInTriangle(pX, pY, pZ, v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z);
    }

    /**
     * Test whether the projection of the point onto the triangle's plane lies inside the
     * triangle.
     * <p>
     * See <a href="http://www.peroxide.dk/papers/collision/collision.pdf">Improved Collision detection and Response</a>.
     * <p>
     * Valid input: the package defaults apply; {@code epsilon} must not be
     * negative.
     *
     * @param pX the x coordinate of the point to test
     * @param pY the y coordinate of the point to test
     * @param pZ the z coordinate of the point to test
     * @param v0X the x coordinate of the first vertex
     * @param v0Y the y coordinate of the first vertex
     * @param v0Z the z coordinate of the first vertex
     * @param v1X the x coordinate of the second vertex
     * @param v1Y the y coordinate of the second vertex
     * @param v1Z the z coordinate of the second vertex
     * @param v2X the x coordinate of the third vertex
     * @param v2Y the y coordinate of the third vertex
     * @param v2Z the z coordinate of the third vertex
     * @param epsilon the cutoff for the squared sine of the angle between the first two
     *         edges. At or below this value the triangle contains no points. The default is
     *         {@code 2^-98}
     * @return <code>true</code> if the projection of the point lies inside the triangle
     */
    public static boolean testPointInTriangle(double pX, double pY, double pZ, double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z, double epsilon) {
        return IntersectionGend.testPointInTriangle(pX, pY, pZ, v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, epsilon);
    }

    /**
     * Find the near and far intersections of the ray with the sphere. The parameters use
     * {@code p(t) = origin + t * dir}. Use a unit direction and pass the squared radius. A
     * tangent ray counts as a miss. A ray that starts inside counts as a hit. In that case the
     * near parameter is negative. For a small, distant sphere, both parameters can round to the
     * same value.
     * <p>
     * See <a href="http://www.scratchapixel.com/lessons/3d-basic-rendering/minimal-ray-tracer-rendering-simple-shapes/ray-sphere-intersection">Ray-sphere intersection</a>.
     * <p>
     * Valid input: {@code (dirX, dirY, dirZ)} must have unit length; {@code radiusSquared} must
     * not be negative.
     *
     * @param originX the x coordinate of the ray's origin
     * @param originY the y coordinate of the ray's origin
     * @param originZ the z coordinate of the ray's origin
     * @param dirX the x coordinate of the ray's normalized direction
     * @param dirY the y coordinate of the ray's normalized direction
     * @param dirZ the z coordinate of the ray's normalized direction
     * @param centerX the x coordinate of the sphere's center
     * @param centerY the y coordinate of the sphere's center
     * @param centerZ the z coordinate of the sphere's center
     * @param radiusSquared the sphere radius squared
     * @param result receives the near and far parameters on a hit
     * @return <code>true</code> if the ray intersects the sphere
     */
    public static boolean intersectRaySphere(double originX, double originY, double originZ, double dirX, double dirY, double dirZ,
            double centerX, double centerY, double centerZ, double radiusSquared, @Mutated Double2 result) {
        return IntersectionGend.intersectRaySphere(originX, originY, originZ, dirX, dirY, dirZ, centerX, centerY, centerZ, radiusSquared, result);
    }

    /**
     * Find the near and far intersections of the ray with the sphere. The parameters use
     * {@code p(t) = origin + t * dir}. Use a unit direction and pass the squared radius. A
     * tangent ray counts as a miss. A ray that starts inside counts as a hit. In that case the
     * near parameter is negative. For a small, distant sphere, both parameters can round to the
     * same value.
     * <p>
     * See <a href="http://www.scratchapixel.com/lessons/3d-basic-rendering/minimal-ray-tracer-rendering-simple-shapes/ray-sphere-intersection">Ray-sphere intersection</a>.
     * <p>
     * Valid input: {@code dir} must have unit length; {@code radiusSquared} must not be negative.
     *
     * @param origin the ray's origin
     * @param dir the ray's normalized direction
     * @param center the sphere's center
     * @param radiusSquared the sphere radius squared
     * @param result receives the near and far parameters on a hit
     * @return <code>true</code> if the ray intersects the sphere
     */
    public static boolean intersectRaySphere(Double3R origin, Double3R dir, Double3R center, double radiusSquared, @Mutated Double2 result) {
        double[] originData = ((Double3Impl) origin).data;
        double[] dirData = ((Double3Impl) dir).data;
        double[] centerData = ((Double3Impl) center).data;
        return intersectRaySphere(originData[0], originData[1], originData[2], dirData[0], dirData[1], dirData[2], centerData[0], centerData[1], centerData[2], radiusSquared, result);
    }

    /**
     * Find the near and far intersections of the ray with the sphere. The parameters use
     * {@code p(t) = origin + t * dir}. Use a unit direction and pass the squared radius. A
     * tangent ray counts as a miss. A ray that starts inside counts as a hit. In that case the
     * near parameter is negative. For a small, distant sphere, both parameters can round to the
     * same value.
     * <p>
     * See <a href="http://www.scratchapixel.com/lessons/3d-basic-rendering/minimal-ray-tracer-rendering-simple-shapes/ray-sphere-intersection">Ray-sphere intersection</a>.
     * <p>
     * Valid input: the direction of {@code ray} must have unit length.
     *
     * @param ray the ray (its direction must be normalized)
     * @param sphere the sphere
     * @param result receives the near and far parameters on a hit
     * @return <code>true</code> if the ray intersects the sphere
     */
    public static boolean intersectRaySphere(DoubleRayR ray, DoubleSphereR sphere, @Mutated Double2 result) {
        double[] rayData = ((DoubleRayImpl) ray).data;
        double[] sphereData = ((DoubleSphereImpl) sphere).data;
        return intersectRaySphere(rayData[0], rayData[1], rayData[2], rayData[3], rayData[4], rayData[5], sphereData[0], sphereData[1], sphereData[2], sphereData[3]*sphereData[3], result);
    }

    /**
     * Test whether the ray intersects the sphere. Use a unit direction and pass the squared
     * radius. A tangent ray counts as a miss. A ray that starts inside counts as a hit.
     * <p>
     * See <a href="http://www.scratchapixel.com/lessons/3d-basic-rendering/minimal-ray-tracer-rendering-simple-shapes/ray-sphere-intersection">Ray-sphere intersection</a>.
     * <p>
     * Valid input: {@code (dirX, dirY, dirZ)} must have unit length; {@code radiusSquared} must
     * not be negative.
     *
     * @param originX the x coordinate of the ray's origin
     * @param originY the y coordinate of the ray's origin
     * @param originZ the z coordinate of the ray's origin
     * @param dirX the x coordinate of the ray's normalized direction
     * @param dirY the y coordinate of the ray's normalized direction
     * @param dirZ the z coordinate of the ray's normalized direction
     * @param centerX the x coordinate of the sphere's center
     * @param centerY the y coordinate of the sphere's center
     * @param centerZ the z coordinate of the sphere's center
     * @param radiusSquared the sphere radius squared
     * @return <code>true</code> if the ray intersects the sphere
     */
    public static boolean testRaySphere(double originX, double originY, double originZ, double dirX, double dirY, double dirZ,
            double centerX, double centerY, double centerZ, double radiusSquared) {
        return IntersectionGend.testRaySphere(originX, originY, originZ, dirX, dirY, dirZ,
                centerX, centerY, centerZ, radiusSquared);
    }

    /**
     * Test whether the ray intersects the sphere. Use a unit direction and pass the squared
     * radius. A tangent ray counts as a miss. A ray that starts inside counts as a hit.
     * <p>
     * See <a href="http://www.scratchapixel.com/lessons/3d-basic-rendering/minimal-ray-tracer-rendering-simple-shapes/ray-sphere-intersection">Ray-sphere intersection</a>.
     * <p>
     * Valid input: {@code dir} must have unit length; {@code radiusSquared} must not be negative.
     *
     * @param origin the ray's origin
     * @param dir the ray's normalized direction
     * @param center the sphere's center
     * @param radiusSquared the sphere radius squared
     * @return <code>true</code> if the ray intersects the sphere
     */
    public static boolean testRaySphere(Double3R origin, Double3R dir, Double3R center, double radiusSquared) {
        double[] originData = ((Double3Impl) origin).data;
        double[] dirData = ((Double3Impl) dir).data;
        double[] centerData = ((Double3Impl) center).data;
        return testRaySphere(originData[0], originData[1], originData[2], dirData[0], dirData[1], dirData[2], centerData[0], centerData[1], centerData[2], radiusSquared);
    }

    /**
     * Test whether the ray intersects the sphere. Use a unit direction and pass the squared
     * radius. A tangent ray counts as a miss. A ray that starts inside counts as a hit.
     * <p>
     * See <a href="http://www.scratchapixel.com/lessons/3d-basic-rendering/minimal-ray-tracer-rendering-simple-shapes/ray-sphere-intersection">Ray-sphere intersection</a>.
     * <p>
     * Valid input: the direction of {@code ray} must have unit length.
     *
     * @param ray the ray (its direction must be normalized)
     * @param sphere the sphere
     * @return <code>true</code> if the ray intersects the sphere
     */
    public static boolean testRaySphere(DoubleRayR ray, DoubleSphereR sphere) {
        double[] rayData = ((DoubleRayImpl) ray).data;
        double[] sphereData = ((DoubleSphereImpl) sphere).data;
        return testRaySphere(rayData[0], rayData[1], rayData[2], rayData[3], rayData[4], rayData[5], sphereData[0], sphereData[1], sphereData[2], sphereData[3]*sphereData[3]);
    }

    /**
     * Test whether the line segment intersects the sphere.
     * <p>
     * See <a href="http://paulbourke.net/geometry/circlesphere/index.html#linesphere">Line-sphere intersection</a>.
     * <p>
     * Valid input: {@code radiusSquared} must not be negative.
     *
     * @param p0X the x coordinate of the first endpoint
     * @param p0Y the y coordinate of the first endpoint
     * @param p0Z the z coordinate of the first endpoint
     * @param p1X the x coordinate of the second endpoint
     * @param p1Y the y coordinate of the second endpoint
     * @param p1Z the z coordinate of the second endpoint
     * @param centerX the x coordinate of the sphere's center
     * @param centerY the y coordinate of the sphere's center
     * @param centerZ the z coordinate of the sphere's center
     * @param radiusSquared the sphere radius squared
     * @return <code>true</code> if the line segment intersects the sphere
     */
    public static boolean testLineSegmentSphere(double p0X, double p0Y, double p0Z, double p1X, double p1Y, double p1Z,
            double centerX, double centerY, double centerZ, double radiusSquared) {
        return IntersectionGend.testLineSegmentSphere(p0X, p0Y, p0Z, p1X, p1Y, p1Z, centerX, centerY, centerZ, radiusSquared);
    }

    /**
     * Test whether the line segment intersects the sphere.
     * <p>
     * See <a href="http://paulbourke.net/geometry/circlesphere/index.html#linesphere">Line-sphere intersection</a>.
     * <p>
     * Valid input: {@code radiusSquared} must not be negative.
     *
     * @param p0 the line segment's first endpoint
     * @param p1 the line segment's second endpoint
     * @param center the sphere's center
     * @param radiusSquared the sphere radius squared
     * @return <code>true</code> if the line segment intersects the sphere
     */
    public static boolean testLineSegmentSphere(Double3R p0, Double3R p1, Double3R center, double radiusSquared) {
        double[] p0Data = ((Double3Impl) p0).data;
        double[] p1Data = ((Double3Impl) p1).data;
        double[] centerData = ((Double3Impl) center).data;
        return testLineSegmentSphere(p0Data[0], p0Data[1], p0Data[2], p1Data[0], p1Data[1], p1Data[2], centerData[0], centerData[1], centerData[2], radiusSquared);
    }

    /**
     * Find the near and far intersections of the ray with the axis-aligned box. The parameters
     * use {@code p(t) = origin + t * dir}. The direction can have any nonzero length. A single
     * point of contact counts as a miss. A ray that starts inside counts as a hit. In that case
     * the near parameter is negative.
     * <p>
     * See <a href="https://dl.acm.org/citation.cfm?id=1198748">An Efficient and Robust Ray–Box Intersection</a>.
     * <p>
     * Valid input: {@code (dirX, dirY, dirZ)} must be non-zero; {@code (minX, minY, minZ)} must
     * not exceed {@code (maxX, maxY, maxZ)} in any component.
     *
     * @see #intersectRayAabb(Double3R, Double3R, Double3R, Double3R, Double2)
     * @param originX the x coordinate of the ray's origin
     * @param originY the y coordinate of the ray's origin
     * @param originZ the z coordinate of the ray's origin
     * @param dirX the x coordinate of the ray's direction
     * @param dirY the y coordinate of the ray's direction
     * @param dirZ the z coordinate of the ray's direction
     * @param minX the minimum x coordinate of the box
     * @param minY the minimum y coordinate of the box
     * @param minZ the minimum z coordinate of the box
     * @param maxX the maximum x coordinate of the box
     * @param maxY the maximum y coordinate of the box
     * @param maxZ the maximum z coordinate of the box
     * @param result receives the near and far parameters on a hit
     * @return <code>true</code> if the ray intersects the axis-aligned box
     */
    public static boolean intersectRayAabb(double originX, double originY, double originZ, double dirX, double dirY, double dirZ,
            double minX, double minY, double minZ, double maxX, double maxY, double maxZ, @Mutated Double2 result) {
        return IntersectionGend.intersectRayAabb(originX, originY, originZ, dirX, dirY, dirZ, minX, minY, minZ, maxX, maxY, maxZ, result);
    }

    /**
     * Find the near and far intersections of the ray with the axis-aligned box. The parameters
     * use {@code p(t) = origin + t * dir}. The direction can have any nonzero length. A single
     * point of contact counts as a miss. A ray that starts inside counts as a hit. In that case
     * the near parameter is negative.
     * <p>
     * See <a href="https://dl.acm.org/citation.cfm?id=1198748">An Efficient and Robust Ray–Box Intersection</a>.
     * <p>
     * Valid input: {@code dir} must be non-zero; {@code min} must not exceed {@code max} in any
     * component.
     *
     * @see #intersectRayAabb(double, double, double, double, double, double, double, double, double, double, double, double, Double2)
     * @param origin the ray's origin
     * @param dir the ray's direction
     * @param min the minimum corner of the axis-aligned box
     * @param max the maximum corner of the axis-aligned box
     * @param result receives the near and far parameters on a hit
     * @return <code>true</code> if the ray intersects the axis-aligned box
     */
    public static boolean intersectRayAabb(Double3R origin, Double3R dir, Double3R min, Double3R max, @Mutated Double2 result) {
        double[] originData = ((Double3Impl) origin).data;
        double[] dirData = ((Double3Impl) dir).data;
        double[] minData = ((Double3Impl) min).data;
        double[] maxData = ((Double3Impl) max).data;
        return intersectRayAabb(originData[0], originData[1], originData[2], dirData[0], dirData[1], dirData[2], minData[0], minData[1], minData[2], maxData[0], maxData[1], maxData[2], result);
    }

    /**
     * Find the near and far intersections of the ray with the axis-aligned box. The parameters
     * use {@code p(t) = origin + t * dir}. The direction can have any nonzero length. A single
     * point of contact counts as a miss. A ray that starts inside counts as a hit. In that case
     * the near parameter is negative.
     * <p>
     * See <a href="https://dl.acm.org/citation.cfm?id=1198748">An Efficient and Robust Ray–Box Intersection</a>.
     * <p>
     * Valid input: the direction of {@code ray} must be non-zero; the minimum corner of
     * {@code aabb} must not exceed the maximum corner of {@code aabb} in any component.
     *
     * @see #intersectRayAabb(double, double, double, double, double, double, double, double, double, double, double, double, Double2)
     * @param ray the ray
     * @param aabb the AABB
     * @param result receives the near and far parameters on a hit
     * @return <code>true</code> if the ray intersects the axis-aligned box
     */
    public static boolean intersectRayAabb(DoubleRayR ray, DoubleAABBR aabb, @Mutated Double2 result) {
        double[] rayData = ((DoubleRayImpl) ray).data;
        double[] aabbData = ((DoubleAABBImpl) aabb).data;
        return intersectRayAabb(rayData[0], rayData[1], rayData[2], rayData[3], rayData[4], rayData[5], aabbData[0], aabbData[1], aabbData[2], aabbData[3], aabbData[4], aabbData[5], result);
    }

    /**
     * Classify the intersection of the line segment with the axis-aligned box. Store the near and
     * far parameters for {@code p(t) = p0 + t * (p1 - p0)}. An endpoint on the boundary counts as
     * a hit. For grazing contact between endpoints, rounding can affect the result. If only one
     * endpoint is inside, both parameters equal the crossing time. For a segment entirely inside,
     * the entry and exit can lie outside {@code [0, 1]}.
     * <p>
     * See <a href="https://dl.acm.org/citation.cfm?id=1198748">An Efficient and Robust Ray–Box Intersection</a>.
     * <p>
     * Valid input: {@code (minX, minY, minZ)} must not exceed {@code (maxX, maxY, maxZ)} in any
     * component.
     *
     * @see #intersectLineSegmentAabb(Double3R, Double3R, Double3R, Double3R, Double2)
     * @param p0X the x coordinate of the first endpoint
     * @param p0Y the y coordinate of the first endpoint
     * @param p0Z the z coordinate of the first endpoint
     * @param p1X the x coordinate of the second endpoint
     * @param p1Y the y coordinate of the second endpoint
     * @param p1Z the z coordinate of the second endpoint
     * @param minX the minimum x coordinate of the box
     * @param minY the minimum y coordinate of the box
     * @param minZ the minimum z coordinate of the box
     * @param maxX the maximum x coordinate of the box
     * @param maxY the maximum y coordinate of the box
     * @param maxZ the maximum z coordinate of the box
     * @param result receives the near and far parameters on a hit
     * @return {@link #INSIDE}, {@link #OUTSIDE}, {@link #ONE_INTERSECTION} or
     *         {@link #TWO_INTERSECTION}
     */
    public static int intersectLineSegmentAabb(double p0X, double p0Y, double p0Z, double p1X, double p1Y, double p1Z,
            double minX, double minY, double minZ, double maxX, double maxY, double maxZ, @Mutated Double2 result) {
        return IntersectionGend.intersectLineSegmentAabb(p0X, p0Y, p0Z, p1X, p1Y, p1Z,
                minX, minY, minZ, maxX, maxY, maxZ, result);
    }

    /**
     * Classify the intersection of the line segment with the axis-aligned box. Store the near and
     * far parameters for {@code p(t) = p0 + t * (p1 - p0)}. An endpoint on the boundary counts as
     * a hit. For grazing contact between endpoints, rounding can affect the result. If only one
     * endpoint is inside, both parameters equal the crossing time. For a segment entirely inside,
     * the entry and exit can lie outside {@code [0, 1]}.
     * <p>
     * See <a href="https://dl.acm.org/citation.cfm?id=1198748">An Efficient and Robust Ray–Box Intersection</a>.
     * <p>
     * Valid input: {@code min} must not exceed {@code max} in any component.
     *
     * @see #intersectLineSegmentAabb(Double3R, Double3R, Double3R, Double3R, Double2)
     * @param p0 the line segment's first endpoint
     * @param p1 the line segment's second endpoint
     * @param min the minimum corner of the axis-aligned box
     * @param max the maximum corner of the axis-aligned box
     * @param result receives the near and far parameters on a hit
     * @return {@link #INSIDE}, {@link #OUTSIDE}, {@link #ONE_INTERSECTION} or
     *         {@link #TWO_INTERSECTION}
     */
    public static int intersectLineSegmentAabb(Double3R p0, Double3R p1, Double3R min, Double3R max, @Mutated Double2 result) {
        double[] p0Data = ((Double3Impl) p0).data;
        double[] p1Data = ((Double3Impl) p1).data;
        double[] minData = ((Double3Impl) min).data;
        double[] maxData = ((Double3Impl) max).data;
        return intersectLineSegmentAabb(p0Data[0], p0Data[1], p0Data[2], p1Data[0], p1Data[1], p1Data[2], minData[0], minData[1], minData[2], maxData[0], maxData[1], maxData[2], result);
    }


    /**
     * Test whether the ray intersects the axis-aligned box. The direction can have any nonzero
     * length. A single point of contact counts as a miss. A ray that starts inside counts as a
     * hit.
     * <p>
     * See <a href="https://dl.acm.org/citation.cfm?id=1198748">An Efficient and Robust Ray–Box Intersection</a>.
     * <p>
     * Valid input: {@code (dirX, dirY, dirZ)} must be non-zero; {@code (minX, minY, minZ)} must
     * not exceed {@code (maxX, maxY, maxZ)} in any component.
     *
     * @see #testRayAabb(Double3R, Double3R, Double3R, Double3R)
     * @param originX the x coordinate of the ray's origin
     * @param originY the y coordinate of the ray's origin
     * @param originZ the z coordinate of the ray's origin
     * @param dirX the x coordinate of the ray's direction
     * @param dirY the y coordinate of the ray's direction
     * @param dirZ the z coordinate of the ray's direction
     * @param minX the minimum x coordinate of the box
     * @param minY the minimum y coordinate of the box
     * @param minZ the minimum z coordinate of the box
     * @param maxX the maximum x coordinate of the box
     * @param maxY the maximum y coordinate of the box
     * @param maxZ the maximum z coordinate of the box
     * @return <code>true</code> if the ray intersects the axis-aligned box
     */
    public static boolean testRayAabb(double originX, double originY, double originZ, double dirX, double dirY, double dirZ,
            double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
        return IntersectionGend.testRayAabb(originX, originY, originZ, dirX, dirY, dirZ, minX, minY, minZ, maxX, maxY, maxZ);
    }

    /**
     * Test whether the ray intersects the axis-aligned box. The direction can have any nonzero
     * length. A single point of contact counts as a miss. A ray that starts inside counts as a
     * hit.
     * <p>
     * See <a href="https://dl.acm.org/citation.cfm?id=1198748">An Efficient and Robust Ray–Box Intersection</a>.
     * <p>
     * Valid input: {@code dir} must be non-zero; {@code min} must not exceed {@code max} in any
     * component.
     *
     * @see #testRayAabb(double, double, double, double, double, double, double, double, double, double, double, double)
     * @param origin the ray's origin
     * @param dir the ray's direction
     * @param min the minimum corner of the axis-aligned box
     * @param max the maximum corner of the axis-aligned box
     * @return <code>true</code> if the ray intersects the axis-aligned box
     */
    public static boolean testRayAabb(Double3R origin, Double3R dir, Double3R min, Double3R max) {
        double[] originData = ((Double3Impl) origin).data;
        double[] dirData = ((Double3Impl) dir).data;
        double[] minData = ((Double3Impl) min).data;
        double[] maxData = ((Double3Impl) max).data;
        return testRayAabb(originData[0], originData[1], originData[2], dirData[0], dirData[1], dirData[2], minData[0], minData[1], minData[2], maxData[0], maxData[1], maxData[2]);
    }

    /**
     * Test whether the ray intersects the axis-aligned box. The direction can have any nonzero
     * length. A single point of contact counts as a miss. A ray that starts inside counts as a
     * hit.
     * <p>
     * See <a href="https://dl.acm.org/citation.cfm?id=1198748">An Efficient and Robust Ray–Box Intersection</a>.
     * <p>
     * Valid input: the direction of {@code ray} must be non-zero; the minimum corner of
     * {@code aabb} must not exceed the maximum corner of {@code aabb} in any component.
     *
     * @see #testRayAabb(double, double, double, double, double, double, double, double, double, double, double, double)
     * @param ray the ray
     * @param aabb the AABB
     * @return <code>true</code> if the ray intersects the axis-aligned box
     */
    public static boolean testRayAabb(DoubleRayR ray, DoubleAABBR aabb) {
        double[] rayData = ((DoubleRayImpl) ray).data;
        double[] aabbData = ((DoubleAABBImpl) aabb).data;
        return testRayAabb(rayData[0], rayData[1], rayData[2], rayData[3], rayData[4], rayData[5], aabbData[0], aabbData[1], aabbData[2], aabbData[3], aabbData[4], aabbData[5]);
    }

    /**
     * Test whether the ray intersects the front face of the triangle. As in OpenGL's default
     * backface culling, a clockwise triangle viewed along the ray in a right-handed coordinate
     * system counts as a miss.
     * <p>
     * See <a href="http://www.graphics.cornell.edu/pubs/1997/MT97.pdf">Fast, Minimum Storage Ray/Triangle Intersection</a>.
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @see #testRayTriangleFront(Double3R, Double3R, Double3R, Double3R, Double3R, double)
     * @param originX the x coordinate of the ray's origin
     * @param originY the y coordinate of the ray's origin
     * @param originZ the z coordinate of the ray's origin
     * @param dirX the x coordinate of the ray's direction
     * @param dirY the y coordinate of the ray's direction
     * @param dirZ the z coordinate of the ray's direction
     * @param v0X the x coordinate of the first vertex
     * @param v0Y the y coordinate of the first vertex
     * @param v0Z the z coordinate of the first vertex
     * @param v1X the x coordinate of the second vertex
     * @param v1Y the y coordinate of the second vertex
     * @param v1Z the z coordinate of the second vertex
     * @param v2X the x coordinate of the third vertex
     * @param v2Y the y coordinate of the third vertex
     * @param v2Z the z coordinate of the third vertex
     * @param epsilon the minimum value for both the determinant and the ray parameter
     *         {@code t}. The determinant scales with the direction length and the triangle area.
     * @return <code>true</code> if the ray intersects the front face of the triangle
     */
    public static boolean testRayTriangleFront(double originX, double originY, double originZ, double dirX, double dirY, double dirZ,
            double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z,
            double epsilon) {
        return IntersectionGend.testRayTriangleFront(originX, originY, originZ, dirX, dirY, dirZ, v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, epsilon);
    }

    /**
     * Test whether the ray intersects the front face of the triangle. As in OpenGL's default
     * backface culling, a clockwise triangle viewed along the ray in a right-handed coordinate
     * system counts as a miss.
     * <p>
     * See <a href="http://www.graphics.cornell.edu/pubs/1997/MT97.pdf">Fast, Minimum Storage Ray/Triangle Intersection</a>.
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @see #testRayTriangleFront(double, double, double, double, double, double, double, double, double, double, double, double, double, double, double, double)
     * @param origin the ray's origin
     * @param dir the ray's direction
     * @param v0 the position of the first vertex
     * @param v1 the position of the second vertex
     * @param v2 the position of the third vertex
     * @param epsilon the minimum value for both the determinant and the ray parameter
     *         {@code t}. The determinant scales with the direction length and the triangle area.
     * @return <code>true</code> if the ray intersects the front face of the triangle
     */
    public static boolean testRayTriangleFront(Double3R origin, Double3R dir, Double3R v0, Double3R v1, Double3R v2, double epsilon) {
        double[] originData = ((Double3Impl) origin).data;
        double[] dirData = ((Double3Impl) dir).data;
        double[] v0Data = ((Double3Impl) v0).data;
        double[] v1Data = ((Double3Impl) v1).data;
        double[] v2Data = ((Double3Impl) v2).data;
        return testRayTriangleFront(originData[0], originData[1], originData[2], dirData[0], dirData[1], dirData[2], v0Data[0], v0Data[1], v0Data[2], v1Data[0], v1Data[1], v1Data[2], v2Data[0], v2Data[1], v2Data[2], epsilon);
    }

    /**
     * Test whether the ray intersects either side of the triangle, regardless of vertex winding.
     * <p>
     * See <a href="http://www.graphics.cornell.edu/pubs/1997/MT97.pdf">Fast, Minimum Storage Ray/Triangle Intersection</a>.
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @see #testRayTriangle(Double3R, Double3R, Double3R, Double3R, Double3R, double)
     * @param originX the x coordinate of the ray's origin
     * @param originY the y coordinate of the ray's origin
     * @param originZ the z coordinate of the ray's origin
     * @param dirX the x coordinate of the ray's direction
     * @param dirY the y coordinate of the ray's direction
     * @param dirZ the z coordinate of the ray's direction
     * @param v0X the x coordinate of the first vertex
     * @param v0Y the y coordinate of the first vertex
     * @param v0Z the z coordinate of the first vertex
     * @param v1X the x coordinate of the second vertex
     * @param v1Y the y coordinate of the second vertex
     * @param v1Z the z coordinate of the second vertex
     * @param v2X the x coordinate of the third vertex
     * @param v2Y the y coordinate of the third vertex
     * @param v2Z the z coordinate of the third vertex
     * @param epsilon the minimum value for both the absolute determinant and the ray
     *         parameter {@code t}. Smaller determinants indicate nearly parallel rays. The
     *         determinant scales with the direction length and the triangle area.
     * @return <code>true</code> if the ray intersects the triangle
     */
    public static boolean testRayTriangle(double originX, double originY, double originZ, double dirX, double dirY, double dirZ,
            double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z,
            double epsilon) {
        return IntersectionGend.testRayTriangle(originX, originY, originZ, dirX, dirY, dirZ, v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, epsilon);
    }

    /**
     * Test whether the ray intersects either side of the triangle, regardless of vertex winding.
     * <p>
     * See <a href="http://www.graphics.cornell.edu/pubs/1997/MT97.pdf">Fast, Minimum Storage Ray/Triangle Intersection</a>.
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @see #testRayTriangle(double, double, double, double, double, double, double, double, double, double, double, double, double, double, double, double)
     * @param origin the ray's origin
     * @param dir the ray's direction
     * @param v0 the position of the first vertex
     * @param v1 the position of the second vertex
     * @param v2 the position of the third vertex
     * @param epsilon the minimum value for both the absolute determinant and the ray
     *         parameter {@code t}. Smaller determinants indicate nearly parallel rays. The
     *         determinant scales with the direction length and the triangle area.
     * @return <code>true</code> if the ray intersects the triangle
     */
    public static boolean testRayTriangle(Double3R origin, Double3R dir, Double3R v0, Double3R v1, Double3R v2, double epsilon) {
        double[] originData = ((Double3Impl) origin).data;
        double[] dirData = ((Double3Impl) dir).data;
        double[] v0Data = ((Double3Impl) v0).data;
        double[] v1Data = ((Double3Impl) v1).data;
        double[] v2Data = ((Double3Impl) v2).data;
        return testRayTriangle(originData[0], originData[1], originData[2], dirData[0], dirData[1], dirData[2], v0Data[0], v0Data[1], v0Data[2], v1Data[0], v1Data[1], v1Data[2], v2Data[0], v2Data[1], v2Data[2], epsilon);
    }

    /**
     * Find where the ray intersects the front face of the triangle. As in OpenGL's default
     * backface culling, a clockwise triangle viewed along the ray in a right-handed coordinate
     * system counts as a miss.
     * <p>
     * See <a href="http://www.graphics.cornell.edu/pubs/1997/MT97.pdf">Fast, Minimum Storage Ray/Triangle Intersection</a>.
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @see #testRayTriangleFront(Double3R, Double3R, Double3R, Double3R, Double3R, double)
     * @param originX the x coordinate of the ray's origin
     * @param originY the y coordinate of the ray's origin
     * @param originZ the z coordinate of the ray's origin
     * @param dirX the x coordinate of the ray's direction
     * @param dirY the y coordinate of the ray's direction
     * @param dirZ the z coordinate of the ray's direction
     * @param v0X the x coordinate of the first vertex
     * @param v0Y the y coordinate of the first vertex
     * @param v0Z the z coordinate of the first vertex
     * @param v1X the x coordinate of the second vertex
     * @param v1Y the y coordinate of the second vertex
     * @param v1Z the z coordinate of the second vertex
     * @param v2X the x coordinate of the third vertex
     * @param v2Y the y coordinate of the third vertex
     * @param v2Z the z coordinate of the third vertex
     * @param epsilon the threshold the determinant must exceed to rule out nearly parallel
     *         rays. The determinant scales with the direction length and the triangle area.
     * @return the intersection parameter {@code t} in {@code origin + t * dir}, or
     *         {@code -1.0} on a miss
     */
    public static double intersectRayTriangleFront(double originX, double originY, double originZ, double dirX, double dirY, double dirZ,
            double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z,
            double epsilon) {
        return IntersectionGend.intersectRayTriangleFront(originX, originY, originZ, dirX, dirY, dirZ, v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, epsilon);
    }

    /**
     * Find where the ray intersects the front face of the triangle. As in OpenGL's default
     * backface culling, a clockwise triangle viewed along the ray in a right-handed coordinate
     * system counts as a miss.
     * <p>
     * See <a href="http://www.graphics.cornell.edu/pubs/1997/MT97.pdf">Fast, Minimum Storage Ray/Triangle Intersection</a>.
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @see #intersectRayTriangleFront(double, double, double, double, double, double, double, double, double, double, double, double, double, double, double, double)
     * @param origin the ray's origin
     * @param dir the ray's direction
     * @param v0 the position of the first vertex
     * @param v1 the position of the second vertex
     * @param v2 the position of the third vertex
     * @param epsilon the threshold the determinant must exceed to rule out nearly parallel
     *         rays. The determinant scales with the direction length and the triangle area.
     * @return the intersection parameter {@code t} in {@code origin + t * dir}, or
     *         {@code -1.0} on a miss
     */
    public static double intersectRayTriangleFront(Double3R origin, Double3R dir, Double3R v0, Double3R v1, Double3R v2, double epsilon) {
        double[] originData = ((Double3Impl) origin).data;
        double[] dirData = ((Double3Impl) dir).data;
        double[] v0Data = ((Double3Impl) v0).data;
        double[] v1Data = ((Double3Impl) v1).data;
        double[] v2Data = ((Double3Impl) v2).data;
        return intersectRayTriangleFront(originData[0], originData[1], originData[2], dirData[0], dirData[1], dirData[2], v0Data[0], v0Data[1], v0Data[2], v1Data[0], v1Data[1], v1Data[2], v2Data[0], v2Data[1], v2Data[2], epsilon);
    }

    /**
     * Find where the ray intersects either side of the triangle, regardless of vertex winding.
     * <p>
     * See <a href="http://www.graphics.cornell.edu/pubs/1997/MT97.pdf">Fast, Minimum Storage Ray/Triangle Intersection</a>.
     * <p>
     * Valid input: {@code (dirX, dirY, dirZ)} must be non-zero; {@code epsilon} must not be
     * negative.
     *
     * @see #testRayTriangle(Double3R, Double3R, Double3R, Double3R, Double3R, double)
     * @param originX the x coordinate of the ray's origin
     * @param originY the y coordinate of the ray's origin
     * @param originZ the z coordinate of the ray's origin
     * @param dirX the x coordinate of the ray's direction
     * @param dirY the y coordinate of the ray's direction
     * @param dirZ the z coordinate of the ray's direction
     * @param v0X the x coordinate of the first vertex
     * @param v0Y the y coordinate of the first vertex
     * @param v0Z the z coordinate of the first vertex
     * @param v1X the x coordinate of the second vertex
     * @param v1Y the y coordinate of the second vertex
     * @param v1Z the z coordinate of the second vertex
     * @param v2X the x coordinate of the third vertex
     * @param v2Y the y coordinate of the third vertex
     * @param v2Z the z coordinate of the third vertex
     * @param epsilon the minimum absolute determinant. Smaller values indicate a nearly
     *         parallel ray. The determinant scales with the direction length and the triangle
     *         area.
     * @return the intersection parameter {@code t} in {@code origin + t * dir}, or
     *         {@code -1.0} on a miss
     */
    public static double intersectRayTriangle(double originX, double originY, double originZ, double dirX, double dirY, double dirZ,
            double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z,
            double epsilon) {
        return IntersectionGend.intersectRayTriangle(originX, originY, originZ, dirX, dirY, dirZ, v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, epsilon);
    }

    /**
     * Find where the ray intersects either side of the triangle, regardless of vertex winding.
     * <p>
     * See <a href="http://www.graphics.cornell.edu/pubs/1997/MT97.pdf">Fast, Minimum Storage Ray/Triangle Intersection</a>.
     * <p>
     * Valid input: {@code dir} must be non-zero; {@code epsilon} must not be negative.
     *
     * @see #intersectRayTriangle(double, double, double, double, double, double, double, double, double, double, double, double, double, double, double, double)
     * @param origin the ray's origin
     * @param dir the ray's direction
     * @param v0 the position of the first vertex
     * @param v1 the position of the second vertex
     * @param v2 the position of the third vertex
     * @param epsilon the minimum absolute determinant. Smaller values indicate a nearly
     *         parallel ray. The determinant scales with the direction length and the triangle
     *         area.
     * @return the intersection parameter {@code t} in {@code origin + t * dir}, or
     *         {@code -1.0} on a miss
     */
    public static double intersectRayTriangle(Double3R origin, Double3R dir, Double3R v0, Double3R v1, Double3R v2, double epsilon) {
        double[] originData = ((Double3Impl) origin).data;
        double[] dirData = ((Double3Impl) dir).data;
        double[] v0Data = ((Double3Impl) v0).data;
        double[] v1Data = ((Double3Impl) v1).data;
        double[] v2Data = ((Double3Impl) v2).data;
        return intersectRayTriangle(originData[0], originData[1], originData[2], dirData[0], dirData[1], dirData[2], v0Data[0], v0Data[1], v0Data[2], v1Data[0], v1Data[1], v1Data[2], v2Data[0], v2Data[1], v2Data[2], epsilon);
    }

    /**
     * Test whether the segment intersects either side of the triangle. Both endpoints count,
     * regardless of segment direction or triangle winding. Adjacent segments agree on which side
     * of the plane their shared endpoint lies.
     * <p>
     * Rounding can affect hits on an edge or vertex. If those cases matter, use
     * {@link #findClosestPointsLineSegmentTriangle} with a distance tolerance.
     * <p>
     * See <a href="http://www.graphics.cornell.edu/pubs/1997/MT97.pdf">Fast, Minimum Storage Ray/Triangle Intersection</a>.
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @see #testLineSegmentTriangle(Double3R, Double3R, Double3R, Double3R, Double3R, double)
     * @param p0X the x coordinate of the first endpoint
     * @param p0Y the y coordinate of the first endpoint
     * @param p0Z the z coordinate of the first endpoint
     * @param p1X the x coordinate of the second endpoint
     * @param p1Y the y coordinate of the second endpoint
     * @param p1Z the z coordinate of the second endpoint
     * @param v0X the x coordinate of the first vertex
     * @param v0Y the y coordinate of the first vertex
     * @param v0Z the z coordinate of the first vertex
     * @param v1X the x coordinate of the second vertex
     * @param v1Y the y coordinate of the second vertex
     * @param v1Z the z coordinate of the second vertex
     * @param v2X the x coordinate of the third vertex
     * @param v2Y the y coordinate of the third vertex
     * @param v2Z the z coordinate of the third vertex
     * @param epsilon the minimum absolute determinant. Smaller values indicate a nearly
     *         parallel segment. The determinant scales with the segment length and the triangle
     *         area.
     * @return <code>true</code> if the line segment intersects the triangle
     */
    public static boolean testLineSegmentTriangle(double p0X, double p0Y, double p0Z, double p1X, double p1Y, double p1Z,
            double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z,
            double epsilon) {
        return IntersectionGend.testLineSegmentTriangle(p0X, p0Y, p0Z, p1X, p1Y, p1Z, v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, epsilon);
    }

    /**
     * Test whether the segment intersects either side of the triangle. Both endpoints count,
     * regardless of segment direction or triangle winding. Adjacent segments agree on which side
     * of the plane their shared endpoint lies.
     * <p>
     * Rounding can affect hits on an edge or vertex. If those cases matter, use
     * {@link #findClosestPointsLineSegmentTriangle} with a distance tolerance.
     * <p>
     * See <a href="http://www.graphics.cornell.edu/pubs/1997/MT97.pdf">Fast, Minimum Storage Ray/Triangle Intersection</a>.
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @see #testLineSegmentTriangle(double, double, double, double, double, double, double, double, double, double, double, double, double, double, double, double)
     * @param p0 the line segment's first endpoint
     * @param p1 the line segment's second endpoint
     * @param v0 the position of the first vertex
     * @param v1 the position of the second vertex
     * @param v2 the position of the third vertex
     * @param epsilon the minimum absolute determinant. Smaller values indicate a nearly
     *         parallel segment. The determinant scales with the segment length and the triangle
     *         area.
     * @return <code>true</code> if the line segment intersects the triangle
     */
    public static boolean testLineSegmentTriangle(Double3R p0, Double3R p1, Double3R v0, Double3R v1, Double3R v2, double epsilon) {
        double[] p0Data = ((Double3Impl) p0).data;
        double[] p1Data = ((Double3Impl) p1).data;
        double[] v0Data = ((Double3Impl) v0).data;
        double[] v1Data = ((Double3Impl) v1).data;
        double[] v2Data = ((Double3Impl) v2).data;
        return testLineSegmentTriangle(p0Data[0], p0Data[1], p0Data[2], p1Data[0], p1Data[1], p1Data[2], v0Data[0], v0Data[1], v0Data[2], v1Data[0], v1Data[1], v1Data[2], v2Data[0], v2Data[1], v2Data[2], epsilon);
    }

    /**
     * Find where the segment intersects either side of the triangle. Both endpoints count,
     * regardless of segment direction or triangle winding. Adjacent segments agree on which side
     * of the plane their shared endpoint lies.
     * <p>
     * Rounding can affect hits on an edge or vertex. If those cases matter, use
     * {@link #findClosestPointsLineSegmentTriangle} with a distance tolerance.
     * <p>
     * See <a href="http://www.graphics.cornell.edu/pubs/1997/MT97.pdf">Fast, Minimum Storage Ray/Triangle Intersection</a>.
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @see #intersectLineSegmentTriangle(Double3R, Double3R, Double3R, Double3R, Double3R, double, Double3)
     * @param p0X the x coordinate of the first endpoint
     * @param p0Y the y coordinate of the first endpoint
     * @param p0Z the z coordinate of the first endpoint
     * @param p1X the x coordinate of the second endpoint
     * @param p1Y the y coordinate of the second endpoint
     * @param p1Z the z coordinate of the second endpoint
     * @param v0X the x coordinate of the first vertex
     * @param v0Y the y coordinate of the first vertex
     * @param v0Z the z coordinate of the first vertex
     * @param v1X the x coordinate of the second vertex
     * @param v1Y the y coordinate of the second vertex
     * @param v1Z the z coordinate of the second vertex
     * @param v2X the x coordinate of the third vertex
     * @param v2Y the y coordinate of the third vertex
     * @param v2Z the z coordinate of the third vertex
     * @param epsilon the minimum absolute determinant. Smaller values indicate a nearly
     *         parallel segment. The determinant scales with the segment length and the triangle
     *         area.
     * @param intersectionPoint the intersection point
     * @return <code>true</code> if the line segment intersects the triangle
     */
    public static boolean intersectLineSegmentTriangle(double p0X, double p0Y, double p0Z, double p1X, double p1Y, double p1Z,
            double v0X, double v0Y, double v0Z, double v1X, double v1Y, double v1Z, double v2X, double v2Y, double v2Z,
            double epsilon, @Mutated Double3 intersectionPoint) {
        return IntersectionGend.intersectLineSegmentTriangle(p0X, p0Y, p0Z, p1X, p1Y, p1Z, v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, epsilon, intersectionPoint);
    }

    /**
     * Find where the segment intersects either side of the triangle. Both endpoints count,
     * regardless of segment direction or triangle winding. Adjacent segments agree on which side
     * of the plane their shared endpoint lies.
     * <p>
     * Rounding can affect hits on an edge or vertex. If those cases matter, use
     * {@link #findClosestPointsLineSegmentTriangle} with a distance tolerance.
     * <p>
     * See <a href="http://www.graphics.cornell.edu/pubs/1997/MT97.pdf">Fast, Minimum Storage Ray/Triangle Intersection</a>.
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @see #intersectLineSegmentTriangle(double, double, double, double, double, double, double, double, double, double, double, double, double, double, double, double, Double3)
     * @param p0 the line segment's first endpoint
     * @param p1 the line segment's second endpoint
     * @param v0 the position of the first vertex
     * @param v1 the position of the second vertex
     * @param v2 the position of the third vertex
     * @param epsilon the minimum absolute determinant. Smaller values indicate a nearly
     *         parallel segment. The determinant scales with the segment length and the triangle
     *         area.
     * @param intersectionPoint the intersection point
     * @return <code>true</code> if the line segment intersects the triangle
     */
    public static boolean intersectLineSegmentTriangle(Double3R p0, Double3R p1, Double3R v0, Double3R v1, Double3R v2, double epsilon, @Mutated Double3 intersectionPoint) {
        double[] p0Data = ((Double3Impl) p0).data;
        double[] p1Data = ((Double3Impl) p1).data;
        double[] v0Data = ((Double3Impl) v0).data;
        double[] v1Data = ((Double3Impl) v1).data;
        double[] v2Data = ((Double3Impl) v2).data;
        return intersectLineSegmentTriangle(p0Data[0], p0Data[1], p0Data[2], p1Data[0], p1Data[1], p1Data[2], v0Data[0], v0Data[1], v0Data[2], v1Data[0], v1Data[1], v1Data[2], v2Data[0], v2Data[1], v2Data[2], epsilon, intersectionPoint);
    }

    /**
     * Find the intersection of the segment with the plane {@code a*x + b*y + c*z + d = 0}.
     * <p>
     * Valid input: {@code (a, b, c)} must be non-zero.
     *
     * @param p0X the x coordinate of the first endpoint
     * @param p0Y the y coordinate of the first endpoint
     * @param p0Z the z coordinate of the first endpoint
     * @param p1X the x coordinate of the second endpoint
     * @param p1Y the y coordinate of the second endpoint
     * @param p1Z the z coordinate of the second endpoint
     * @param a the x coefficient in the plane equation
     * @param b the y coefficient in the plane equation
     * @param c the z coefficient in the plane equation
     * @param d the constant in the plane equation
     * @param intersectionPoint the intersection point
     * @return <code>true</code> if the line segment intersects the plane
     */
    public static boolean intersectLineSegmentPlane(double p0X, double p0Y, double p0Z, double p1X, double p1Y, double p1Z,
            double a, double b, double c, double d, @Mutated Double3 intersectionPoint) {
        return IntersectionGend.intersectLineSegmentPlane(p0X, p0Y, p0Z, p1X, p1Y, p1Z, a, b, c, d, intersectionPoint);
    }

    /**
     * Test whether the line {@code a*x + b*y + c = 0} intersects the circle.
     * <p>
     * See <a href="http://math.stackexchange.com/questions/943383/determine-circle-of-intersection-of-plane-and-sphere">Finding the circle where a plane cuts a sphere</a>.
     * <p>
     * Valid input: {@code (a, b)} must be non-zero; {@code radius} must not be negative.
     *
     * @param a the x coefficient in the line equation
     * @param b the y coefficient in the line equation
     * @param c the constant in the line equation
     * @param centerX the x coordinate of the circle's center
     * @param centerY the y coordinate of the circle's center
     * @param radius the radius of the circle
     * @return <code>true</code> if the line intersects the circle
     */
    public static boolean testLineCircle(double a, double b, double c, double centerX, double centerY, double radius) {
        return IntersectionGend.testLineCircle(a, b, c, centerX, centerY, radius);
    }

    /**
     * Find the chord where the line cuts the circle. Store its midpoint in {@code (x, y)} and
     * half its length in {@code z}. A tangent line gives a half-length of zero.
     * <p>
     * See <a href="http://math.stackexchange.com/questions/943383/determine-circle-of-intersection-of-plane-and-sphere">Finding the circle where a plane cuts a sphere</a>.
     * <p>
     * Valid input: {@code (a, b)} must be non-zero; {@code radius} must not be negative.
     *
     * @param a the x coefficient in the line equation
     * @param b the y coefficient in the line equation
     * @param c the constant in the line equation
     * @param centerX the x coordinate of the circle's center
     * @param centerY the y coordinate of the circle's center
     * @param radius the radius of the circle
     * @param intersectionCenterAndHL receives the segment midpoint in {@code (x, y)} and
     *         its half-length in {@code z}
     * @return <code>true</code> if the line intersects the circle
     */
    public static boolean intersectLineCircle(double a, double b, double c, double centerX, double centerY, double radius, @Mutated Double3 intersectionCenterAndHL) {
        return IntersectionGend.intersectLineCircle(a, b, c, centerX, centerY, radius, intersectionCenterAndHL);
    }

    /**
     * Find the chord where the line cuts the circle. Store its midpoint in {@code (x, y)} and
     * half its length in {@code z}. A tangent line gives a half-length of zero.
     * <p>
     * See <a href="http://math.stackexchange.com/questions/943383/determine-circle-of-intersection-of-plane-and-sphere">Finding the circle where a plane cuts a sphere</a>.
     * <p>
     * Valid input: {@code (x0, y0)} and {@code (x1, y1)} must differ; {@code radius} must not be
     * negative.
     *
     * @param x0 the x coordinate of the first point on the line
     * @param y0 the y coordinate of the first point on the line
     * @param x1 the x coordinate of the second point on the line
     * @param y1 the y coordinate of the second point on the line
     * @param centerX the x coordinate of the circle's center
     * @param centerY the y coordinate of the circle's center
     * @param radius the radius of the circle
     * @param intersectionCenterAndHL receives the segment midpoint in {@code (x, y)} and
     *         its half-length in {@code z}
     * @return <code>true</code> if the line intersects the circle
     */
    public static boolean intersectLineCircle(double x0, double y0, double x1, double y1, double centerX, double centerY, double radius, @Mutated Double3 intersectionCenterAndHL) {
        return IntersectionGend.intersectLineCircle(x0, y0, x1, y1, centerX, centerY, radius, intersectionCenterAndHL);
    }

    /**
     * Test whether the axis-aligned rectangle intersects the line.
     * <p>
     * See <a href="http://www.lighthouse3d.com/tutorials/view-frustum-culling/geometric-approach-testing-boxes-ii/">Testing boxes against frustum planes</a>.
     * <p>
     * Valid input: {@code (minX, minY)} must not exceed {@code (maxX, maxY)} in any component;
     * {@code (a, b)} must be non-zero.
     *
     * @param minX the minimum x coordinate of the rectangle
     * @param minY the minimum y coordinate of the rectangle
     * @param maxX the maximum x coordinate of the rectangle
     * @param maxY the maximum y coordinate of the rectangle
     * @param a the x coefficient in the line equation
     * @param b the y coefficient in the line equation
     * @param c the constant in the plane equation
     * @return <code>true</code> if the axis-aligned rectangle intersects the line
     */
    public static boolean testAarLine(double minX, double minY, double maxX, double maxY, double a, double b, double c) {
        return IntersectionGend.testAarLine(minX, minY, maxX, maxY, a, b, c);
    }

    /**
     * Test whether the axis-aligned rectangle intersects the line.
     * <p>
     * See <a href="http://www.lighthouse3d.com/tutorials/view-frustum-culling/geometric-approach-testing-boxes-ii/">Testing boxes against frustum planes</a>.
     * <p>
     * Valid input: {@code min} must not exceed {@code max} in any component; {@code (a, b)} must
     * be non-zero.
     *
     * @param min the minimum corner of the axis-aligned rectangle
     * @param max the maximum corner of the axis-aligned rectangle
     * @param a the x coefficient in the line equation
     * @param b the y coefficient in the line equation
     * @param c the constant in the line equation
     * @return <code>true</code> if the axis-aligned rectangle intersects the line
     */
    public static boolean testAarLine(Double2R min, Double2R max, double a, double b, double c) {
        double[] minData = ((Double2Impl) min).data;
        double[] maxData = ((Double2Impl) max).data;
        return testAarLine(minData[0], minData[1], maxData[0], maxData[1], a, b, c);
    }

    /**
     * Test whether the axis-aligned rectangle intersects the line.
     * <p>
     * See <a href="http://www.lighthouse3d.com/tutorials/view-frustum-culling/geometric-approach-testing-boxes-ii/">Testing boxes against frustum planes</a>.
     * <p>
     * Valid input: {@code (minX, minY)} must not exceed {@code (maxX, maxY)} in any component;
     * {@code (x0, y0)} and {@code (x1, y1)} must differ.
     *
     * @param minX the minimum x coordinate of the rectangle
     * @param minY the minimum y coordinate of the rectangle
     * @param maxX the maximum x coordinate of the rectangle
     * @param maxY the maximum y coordinate of the rectangle
     * @param x0 the x coordinate of the first point on the line
     * @param y0 the y coordinate of the first point on the line
     * @param x1 the x coordinate of the second point on the line
     * @param y1 the y coordinate of the second point on the line
     * @return <code>true</code> if the axis-aligned rectangle intersects the line
     */
    public static boolean testAarLine(double minX, double minY, double maxX, double maxY, double x0, double y0, double x1, double y1) {
        return IntersectionGend.testAarLine(minX, minY, maxX, maxY, x0, y0, x1, y1);
    }

    /**
     * Test whether two axis-aligned rectangles intersect.
     * <p>
     * Valid input: {@code (minXA, minYA)} must not exceed {@code (maxXA, maxYA)} in any
     * component; {@code (minXB, minYB)} must not exceed {@code (maxXB, maxYB)} in any component.
     *
     * @param minXA the x coordinate of the minimum corner of the first axis-aligned rectangle
     * @param minYA the y coordinate of the minimum corner of the first axis-aligned rectangle
     * @param maxXA the x coordinate of the maximum corner of the first axis-aligned rectangle
     * @param maxYA the y coordinate of the maximum corner of the first axis-aligned rectangle
     * @param minXB the x coordinate of the minimum corner of the second axis-aligned rectangle
     * @param minYB the y coordinate of the minimum corner of the second axis-aligned rectangle
     * @param maxXB the x coordinate of the maximum corner of the second axis-aligned rectangle
     * @param maxYB the y coordinate of the maximum corner of the second axis-aligned rectangle
     * @return <code>true</code> if both axis-aligned rectangles intersect
     */
    public static boolean testAarAar(double minXA, double minYA, double maxXA, double maxYA, double minXB, double minYB, double maxXB, double maxYB) {
        return IntersectionGend.testAarAar(minXA, minYA, maxXA, maxYA, minXB, minYB, maxXB, maxYB);
    }

    /**
     * Test whether two axis-aligned rectangles intersect.
     * <p>
     * Valid input: {@code minA} must not exceed {@code maxA} in any component; {@code minB} must
     * not exceed {@code maxB} in any component.
     *
     * @param minA the minimum corner of the first axis-aligned rectangle
     * @param maxA the maximum corner of the first axis-aligned rectangle
     * @param minB the minimum corner of the second axis-aligned rectangle
     * @param maxB the maximum corner of the second axis-aligned rectangle
     * @return <code>true</code> if both axis-aligned rectangles intersect
     */
    public static boolean testAarAar(Double2R minA, Double2R maxA, Double2R minB, Double2R maxB) {
        double[] minAData = ((Double2Impl) minA).data;
        double[] maxAData = ((Double2Impl) maxA).data;
        double[] minBData = ((Double2Impl) minB).data;
        double[] maxBData = ((Double2Impl) maxB).data;
        return testAarAar(minAData[0], minAData[1], maxAData[0], maxAData[1], minBData[0], minBData[1], maxBData[0], maxBData[1]);
    }

    /**
     * Test whether a moving circle meets a stationary circle. Touching counts, including at the
     * start and end of the move. For two moving circles, use the displacement of one relative to
     * the other.
     * <p>
     * Valid input: {@code aR} must not be negative; {@code bR} must not be negative.
     *
     * @param aX the x coordinate of the first circle's center
     * @param aY the y coordinate of the first circle's center
     * @param maX the x coordinate of the first circle's travelled distance vector
     * @param maY the y coordinate of the first circle's travelled distance vector
     * @param aR the radius of the first circle
     * @param bX the x coordinate of the second circle's center
     * @param bY the y coordinate of the second circle's center
     * @param bR the radius of the second circle
     * @return <code>true</code> if the circles intersect
     */
    public static boolean testMovingCircleCircle(double aX, double aY, double maX, double maY, double aR, double bX, double bY, double bR) {
        return IntersectionGend.testMovingCircleCircle(aX, aY, maX, maY, aR, bX, bY, bR);
    }

    /**
     * Test whether a moving circle meets a stationary circle. Touching counts, including at the
     * start and end of the move. For two moving circles, use the displacement of one relative to
     * the other.
     * <p>
     * Valid input: {@code aR} must not be negative; {@code bR} must not be negative.
     *
     * @param centerA the coordinates of the first circle's center
     * @param moveA the coordinates of the first circle's travelled distance vector
     * @param aR the radius of the first circle
     * @param centerB the coordinates of the second circle's center
     * @param bR the radius of the second circle
     * @return <code>true</code> if the circles intersect
     */
    public static boolean testMovingCircleCircle(Double2R centerA, Double2R moveA, double aR, Double2R centerB, double bR) {
        double[] centerAData = ((Double2Impl) centerA).data;
        double[] moveAData = ((Double2Impl) moveA).data;
        double[] centerBData = ((Double2Impl) centerB).data;
        return testMovingCircleCircle(centerAData[0], centerAData[1], moveAData[0], moveAData[1], aR, centerBData[0], centerBData[1], bR);
    }

    /**
     * Find the common chord of two circles given their centers and squared radii. Store its
     * midpoint in {@code (x, y)} and half its length in {@code z}. Return {@code false} if one
     * circle lies strictly inside the other.
     * <p>
     * See <a href="http://gamedev.stackexchange.com/questions/75756/sphere-sphere-intersection-and-circle-sphere-intersection">Sphere-sphere intersection</a>.
     * <p>
     * Valid input: {@code radiusSquaredA} must not be negative; {@code radiusSquaredB} must not
     * be negative.
     *
     * @param aX the x coordinate of the first circle's center
     * @param aY the y coordinate of the first circle's center
     * @param radiusSquaredA the square of the first circle's radius
     * @param bX the x coordinate of the second circle's center
     * @param bY the y coordinate of the second circle's center
     * @param radiusSquaredB the square of the second circle's radius
     * @param intersectionCenterAndHL receives the segment midpoint in {@code (x, y)} and
     *         its half-length in {@code z}
     * @return <code>true</code> if both circles intersect
     */
    public static boolean intersectCircleCircle(double aX, double aY, double radiusSquaredA, double bX, double bY, double radiusSquaredB, @Mutated Double3 intersectionCenterAndHL) {
        return IntersectionGend.intersectCircleCircle(aX, aY, radiusSquaredA, bX, bY, radiusSquaredB, intersectionCenterAndHL);
    }

    /**
     * Find the common chord of two circles given their centers and squared radii. Store its
     * midpoint in {@code (x, y)} and half its length in {@code z}. Return {@code false} if one
     * circle lies strictly inside the other.
     * <p>
     * See <a href="http://gamedev.stackexchange.com/questions/75756/sphere-sphere-intersection-and-circle-sphere-intersection">Sphere-sphere intersection</a>.
     * <p>
     * Valid input: {@code radiusSquaredA} must not be negative; {@code radiusSquaredB} must not
     * be negative.
     *
     * @param centerA the first circle's center
     * @param radiusSquaredA the square of the first circle's radius
     * @param centerB the second circle's center
     * @param radiusSquaredB the square of the second circle's radius
     * @param intersectionCenterAndHL receives the segment midpoint in {@code (x, y)} and
     *         its half-length in {@code z}
     * @return <code>true</code> if both circles intersect
     */
    public static boolean intersectCircleCircle(Double2R centerA, double radiusSquaredA, Double2R centerB, double radiusSquaredB, @Mutated Double3 intersectionCenterAndHL) {
        double[] centerAData = ((Double2Impl) centerA).data;
        double[] centerBData = ((Double2Impl) centerB).data;
        return intersectCircleCircle(centerAData[0], centerAData[1], radiusSquaredA, centerBData[0], centerBData[1], radiusSquaredB, intersectionCenterAndHL);
    }

    /**
     * Test whether two circles overlap, including when one contains the other. Pass the radii
     * directly.
     * <p>
     * See <a href="http://math.stackexchange.com/questions/275514/two-circles-overlap">Overlap of two circles</a>.
     * <p>
     * Valid input: {@code rA} must not be negative; {@code rB} must not be negative.
     *
     * @param aX the x coordinate of the first circle's center
     * @param aY the y coordinate of the first circle's center
     * @param rA the radius of the first circle
     * @param bX the x coordinate of the second circle's center
     * @param bY the y coordinate of the second circle's center
     * @param rB the radius of the second circle
     * @return <code>true</code> if both circles intersect
     */
    public static boolean testCircleCircle(double aX, double aY, double rA, double bX, double bY, double rB) {
        return IntersectionGend.testCircleCircle(aX, aY, rA, bX, bY, rB);
    }

    /**
     * Test whether two circles overlap, including when one contains the other. Pass squared
     * radii.
     * <p>
     * See <a href="http://gamedev.stackexchange.com/questions/75756/sphere-sphere-intersection-and-circle-sphere-intersection">Sphere-sphere intersection</a>.
     * <p>
     * Valid input: {@code radiusSquaredA} must not be negative; {@code radiusSquaredB} must not
     * be negative.
     *
     * @param centerA the first circle's center
     * @param radiusSquaredA the square of the first circle's radius
     * @param centerB the second circle's center
     * @param radiusSquaredB the square of the second circle's radius
     * @return <code>true</code> if both circles intersect
     */
    public static boolean testCircleCircle(Double2R centerA, double radiusSquaredA, Double2R centerB, double radiusSquaredB) {
        double[] centerAData = ((Double2Impl) centerA).data;
        double[] centerBData = ((Double2Impl) centerB).data;
        // The scalar overload expects radii. Only the vector overload takes squared radii.
        return testCircleCircle(centerAData[0], centerAData[1], Math.sqrt(radiusSquaredA), centerBData[0], centerBData[1], Math.sqrt(radiusSquaredB));
    }

    /**
     * Compute the signed distance from the point to the line {@code a*x + b*y + c = 0}.
     * <p>
     * See <a href="http://mathworld.wolfram.com/Point-LineDistance2-Dimensional.html">Point-line distance in 2D</a>.
     * <p>
     * Valid input: {@code (a, b)} must be non-zero.
     *
     * @param pointX the x coordinate of the point
     * @param pointY the y coordinate of the point
     * @param a the x coefficient in the plane equation
     * @param b the y coefficient in the plane equation
     * @param c the constant in the plane equation
     * @return the distance between the point and the line
     */
    public static double distancePointLine(double pointX, double pointY, double a, double b, double c) {
        return IntersectionGend.distancePointLine(pointX, pointY, a, b, c);
    }

    /**
     * Compute the signed distance to the directed line from the first point to the second. Points
     * on the left give negative distances and points on the right give positive distances.
     * <p>
     * See <a href="http://mathworld.wolfram.com/Point-LineDistance2-Dimensional.html">Point-line distance in 2D</a>.
     * <p>
     * Valid input: {@code (x0, y0)} and {@code (x1, y1)} must differ.
     *
     * @param pointX the x coordinate of the point
     * @param pointY the y coordinate of the point
     * @param x0 the x coordinate of the first point on the line
     * @param y0 the y coordinate of the first point on the line
     * @param x1 the x coordinate of the second point on the line
     * @param y1 the y coordinate of the second point on the line
     * @return the distance between the point and the line
     */
    public static double distancePointLine(double pointX, double pointY, double x0, double y0, double x1, double y1) {
        return IntersectionGend.distancePointLine(pointX, pointY, x0, y0, x1, y1);
    }

    /**
     * Compute the distance from the point to the line through the two endpoints.
     * <p>
     * See <a href="http://mathworld.wolfram.com/Point-LineDistance3-Dimensional.html">Point-line distance in 3D</a>.
     * <p>
     * Valid input: {@code (x0, y0, z0)} and {@code (x1, y1, z1)} must differ.
     *
     * @param pX the x coordinate of the point
     * @param pY the y coordinate of the point
     * @param pZ the z coordinate of the point
     * @param x0 the x coordinate of the first point on the line
     * @param y0 the y coordinate of the first point on the line
     * @param z0 the z coordinate of the first point on the line
     * @param x1 the x coordinate of the second point on the line
     * @param y1 the y coordinate of the second point on the line
     * @param z1 the z coordinate of the second point on the line
     * @return the distance between the point and the line
     */
    public static double distancePointLine(double pX, double pY, double pZ,
            double x0, double y0, double z0, double x1, double y1, double z1) {
        return IntersectionGend.distancePointLine(pX, pY, pZ, x0, y0, z0, x1, y1, z1);
    }

    /**
     * Find where the ray meets the front of the line. Return {@code -1.0} if the ray is parallel,
     * points away or starts on the negative side of the line.
     * <p>
     * Valid input: {@code (dirX, dirY)} must be non-zero; {@code (normalX, normalY)} must be
     * non-zero; {@code epsilon} must not be negative.
     *
     * @param originX the x coordinate of the ray's origin
     * @param originY the y coordinate of the ray's origin
     * @param dirX the x coordinate of the ray's direction
     * @param dirY the y coordinate of the ray's direction
     * @param pointX the x coordinate of a point on the line
     * @param pointY the y coordinate of a point on the line
     * @param normalX the x coordinate of the line's normal
     * @param normalY the y coordinate of the line's normal
     * @param epsilon the tolerance for treating the ray as parallel to the line
     * @return the intersection parameter {@code t} in {@code origin + t * dir}, or
     *         {@code -1.0} on a miss
     */
    public static double intersectRayLine(double originX, double originY, double dirX, double dirY, double pointX, double pointY, double normalX, double normalY, double epsilon) {
        return IntersectionGend.intersectRayLine(originX, originY, dirX, dirY, pointX, pointY, normalX, normalY, epsilon);
    }

    /**
     * Find where the ray meets the front of the line. Return {@code -1.0} if the ray is parallel,
     * points away or starts on the negative side of the line.
     * <p>
     * Valid input: {@code dir} must be non-zero; {@code normal} must be non-zero; {@code epsilon}
     * must not be negative.
     *
     * @param origin the ray's origin
     * @param dir the ray's direction
     * @param point a point on the line
     * @param normal the line's normal
     * @param epsilon the tolerance for treating the ray as parallel to the line
     * @return the intersection parameter {@code t} in {@code origin + t * dir}, or
     *         {@code -1.0} on a miss
     */
    public static double intersectRayLine(Double2R origin, Double2R dir, Double2R point, Double2R normal, double epsilon) {
        double[] originData = ((Double2Impl) origin).data;
        double[] dirData = ((Double2Impl) dir).data;
        double[] pointData = ((Double2Impl) point).data;
        double[] normalData = ((Double2Impl) normal).data;
        return intersectRayLine(originData[0], originData[1], dirData[0], dirData[1], pointData[0], pointData[1], normalData[0], normalData[1], epsilon);
    }

    /**
     * Find where the ray meets the segment, including both endpoints. Parallel rays, including
     * collinear ones, count as misses. A ray passing between the outer endpoints of two adjoining
     * segments hits at least one of them, even at their shared endpoint.
     * <p>
     * Valid input: {@code (dirX, dirY)} must be non-zero.
     *
     * @see #intersectRayLineSegment(Double2R, Double2R, Double2R, Double2R)
     * @param originX the x coordinate of the ray's origin
     * @param originY the y coordinate of the ray's origin
     * @param dirX the x coordinate of the ray's direction
     * @param dirY the y coordinate of the ray's direction
     * @param aX the x coordinate of the first endpoint
     * @param aY the y coordinate of the first endpoint
     * @param bX the x coordinate of the second endpoint
     * @param bY the y coordinate of the second endpoint
     * @return the intersection parameter {@code t} in {@code origin + t * dir}, or
     *         {@code -1.0} on a miss
     */
    public static double intersectRayLineSegment(double originX, double originY, double dirX, double dirY, double aX, double aY, double bX, double bY) {
        return IntersectionGend.intersectRayLineSegment(originX, originY, dirX, dirY, aX, aY, bX, bY);
    }

    /**
     * Find where the ray meets the segment, including both endpoints. Parallel rays, including
     * collinear ones, count as misses. A ray passing between the outer endpoints of two adjoining
     * segments hits at least one of them, even at their shared endpoint.
     * <p>
     * Valid input: {@code dir} must be non-zero.
     *
     * @see #intersectRayLineSegment(double, double, double, double, double, double, double, double)
     * @param origin the ray's origin
     * @param dir the ray's direction
     * @param a the line segment's first endpoint
     * @param b the line segment's second endpoint
     * @return the intersection parameter {@code t} in {@code origin + t * dir}, or
     *         {@code -1.0} on a miss
     */
    public static double intersectRayLineSegment(Double2R origin, Double2R dir, Double2R a, Double2R b) {
        double[] originData = ((Double2Impl) origin).data;
        double[] dirData = ((Double2Impl) dir).data;
        double[] aData = ((Double2Impl) a).data;
        double[] bData = ((Double2Impl) b).data;
        return intersectRayLineSegment(originData[0], originData[1], dirData[0], dirData[1], aData[0], aData[1], bData[0], bData[1]);
    }

    /**
     * Test whether the axis-aligned rectangle intersects the circle.
     * <p>
     * See <a href="http://stackoverflow.com/questions/4578967/cube-sphere-intersection-test#answer-4579069">Testing a sphere against a box</a>.
     * <p>
     * Valid input: {@code (minX, minY)} must not exceed {@code (maxX, maxY)} in any component;
     * {@code radiusSquared} must not be negative.
     *
     * @param minX the minimum x coordinate of the rectangle
     * @param minY the minimum y coordinate of the rectangle
     * @param maxX the maximum x coordinate of the rectangle
     * @param maxY the maximum y coordinate of the rectangle
     * @param centerX the x coordinate of the circle's center
     * @param centerY the y coordinate of the circle's center
     * @param radiusSquared the square of the circle's radius
     * @return <code>true</code> if the axis-aligned rectangle intersects the circle
     */
    public static boolean testAarCircle(double minX, double minY, double maxX, double maxY, double centerX, double centerY, double radiusSquared) {
        return IntersectionGend.testAarCircle(minX, minY, maxX, maxY, centerX, centerY, radiusSquared);
    }

    /**
     * Test whether the axis-aligned rectangle intersects the circle.
     * <p>
     * See <a href="http://stackoverflow.com/questions/4578967/cube-sphere-intersection-test#answer-4579069">Testing a sphere against a box</a>.
     * <p>
     * Valid input: {@code min} must not exceed {@code max} in any component;
     * {@code radiusSquared} must not be negative.
     *
     * @param min the minimum corner of the axis-aligned rectangle
     * @param max the maximum corner of the axis-aligned rectangle
     * @param center the circle's center
     * @param radiusSquared the square of the circle's radius
     * @return <code>true</code> if the axis-aligned rectangle intersects the circle
     */
    public static boolean testAarCircle(Double2R min, Double2R max, Double2R center, double radiusSquared) {
        double[] minData = ((Double2Impl) min).data;
        double[] maxData = ((Double2Impl) max).data;
        double[] centerData = ((Double2Impl) center).data;
        return testAarCircle(minData[0], minData[1], maxData[0], maxData[1], centerData[0], centerData[1], radiusSquared);
    }

    /**
     * Store the closest point on the triangle in {@code result}. The return value identifies the
     * vertex, edge or face that contains it.
     * <p>
     * See <i>Real-Time Collision Detection</i>, chapter 5.1.5 "Closest Point on Triangle to
     * Point".
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param v0X the x coordinate of the first vertex of the triangle
     * @param v0Y the y coordinate of the first vertex of the triangle
     * @param v1X the x coordinate of the second vertex of the triangle
     * @param v1Y the y coordinate of the second vertex of the triangle
     * @param v2X the x coordinate of the third vertex of the triangle
     * @param v2Y the y coordinate of the third vertex of the triangle
     * @param pX the x coordinate of the point
     * @param pY the y coordinate of the point
     * @param result receives the closest point
     * @return one of {@link #POINT_ON_TRIANGLE_VERTEX_0},
     *         {@link #POINT_ON_TRIANGLE_VERTEX_1}, {@link #POINT_ON_TRIANGLE_VERTEX_2},
     *         {@link #POINT_ON_TRIANGLE_EDGE_01}, {@link #POINT_ON_TRIANGLE_EDGE_12},
     *         {@link #POINT_ON_TRIANGLE_EDGE_20} or {@link #POINT_ON_TRIANGLE_FACE}
     */
    public static int findClosestPointOnTriangle(double v0X, double v0Y, double v1X, double v1Y, double v2X, double v2Y, double pX, double pY, @Mutated Double2 result) {
        return IntersectionGend.findClosestPointOnTriangle(v0X, v0Y, v1X, v1Y, v2X, v2Y, pX, pY, result);
    }

    /**
     * Store the closest point on the triangle in {@code result}. The return value identifies the
     * vertex, edge or face that contains it.
     * <p>
     * See <i>Real-Time Collision Detection</i>, chapter 5.1.5 "Closest Point on Triangle to
     * Point".
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param v0 the first vertex of the triangle
     * @param v1 the second vertex of the triangle
     * @param v2 the third vertex of the triangle
     * @param p the point
     * @param result receives the closest point
     * @return one of {@link #POINT_ON_TRIANGLE_VERTEX_0},
     *         {@link #POINT_ON_TRIANGLE_VERTEX_1}, {@link #POINT_ON_TRIANGLE_VERTEX_2},
     *         {@link #POINT_ON_TRIANGLE_EDGE_01}, {@link #POINT_ON_TRIANGLE_EDGE_12},
     *         {@link #POINT_ON_TRIANGLE_EDGE_20} or {@link #POINT_ON_TRIANGLE_FACE}
     */
    public static int findClosestPointOnTriangle(Double2R v0, Double2R v1, Double2R v2, Double2R p, @Mutated Double2 result) {
        double[] v0Data = ((Double2Impl) v0).data;
        double[] v1Data = ((Double2Impl) v1).data;
        double[] v2Data = ((Double2Impl) v2).data;
        double[] pData = ((Double2Impl) p).data;
        return findClosestPointOnTriangle(v0Data[0], v0Data[1], v1Data[0], v1Data[1], v2Data[0], v2Data[1], pData[0], pData[1], result);
    }

    /**
     * Find the near and far intersections of the ray with the circle. The parameters use
     * {@code p(t) = origin + t * dir}. Use a unit direction and pass the squared radius. A
     * tangent ray counts as a miss. A ray that starts inside counts as a hit. In that case the
     * near parameter is negative.
     * <p>
     * See <a href="http://www.scratchapixel.com/lessons/3d-basic-rendering/minimal-ray-tracer-rendering-simple-shapes/ray-sphere-intersection">Ray-sphere intersection</a>.
     * <p>
     * Valid input: {@code (dirX, dirY)} must have unit length; {@code radiusSquared} must not be
     * negative.
     *
     * @param originX the x coordinate of the ray's origin
     * @param originY the y coordinate of the ray's origin
     * @param dirX the x coordinate of the ray's normalized direction
     * @param dirY the y coordinate of the ray's normalized direction
     * @param centerX the x coordinate of the circle's center
     * @param centerY the y coordinate of the circle's center
     * @param radiusSquared the circle radius squared
     * @param result receives the near and far parameters on a hit
     * @return <code>true</code> if the ray intersects the circle
     */
    public static boolean intersectRayCircle(double originX, double originY, double dirX, double dirY, 
            double centerX, double centerY, double radiusSquared, @Mutated Double2 result) {
        return IntersectionGend.intersectRayCircle(originX, originY, dirX, dirY, centerX, centerY, radiusSquared, result);
    }

    /**
     * Find the near and far intersections of the ray with the circle. The parameters use
     * {@code p(t) = origin + t * dir}. Use a unit direction and pass the squared radius. A
     * tangent ray counts as a miss. A ray that starts inside counts as a hit. In that case the
     * near parameter is negative.
     * <p>
     * See <a href="http://www.scratchapixel.com/lessons/3d-basic-rendering/minimal-ray-tracer-rendering-simple-shapes/ray-sphere-intersection">Ray-sphere intersection</a>.
     * <p>
     * Valid input: {@code dir} must have unit length; {@code radiusSquared} must not be negative.
     *
     * @param origin the ray's origin
     * @param dir the ray's normalized direction
     * @param center the circle's center
     * @param radiusSquared the circle radius squared
     * @param result receives the near and far parameters on a hit
     * @return <code>true</code> if the ray intersects the circle
     */
    public static boolean intersectRayCircle(Double2R origin, Double2R dir, Double2R center, double radiusSquared, @Mutated Double2 result) {
        double[] originData = ((Double2Impl) origin).data;
        double[] dirData = ((Double2Impl) dir).data;
        double[] centerData = ((Double2Impl) center).data;
        return intersectRayCircle(originData[0], originData[1], dirData[0], dirData[1], centerData[0], centerData[1], radiusSquared, result);
    }

    /**
     * Test whether the ray intersects the circle. Use a unit direction and pass the squared
     * radius. A tangent ray counts as a miss. A ray that starts inside counts as a hit.
     * <p>
     * See <a href="http://www.scratchapixel.com/lessons/3d-basic-rendering/minimal-ray-tracer-rendering-simple-shapes/ray-sphere-intersection">Ray-sphere intersection</a>.
     * <p>
     * Valid input: {@code (dirX, dirY)} must have unit length; {@code radiusSquared} must not be
     * negative.
     *
     * @param originX the x coordinate of the ray's origin
     * @param originY the y coordinate of the ray's origin
     * @param dirX the x coordinate of the ray's normalized direction
     * @param dirY the y coordinate of the ray's normalized direction
     * @param centerX the x coordinate of the circle's center
     * @param centerY the y coordinate of the circle's center
     * @param radiusSquared the circle radius squared
     * @return <code>true</code> if the ray intersects the circle
     */
    public static boolean testRayCircle(double originX, double originY, double dirX, double dirY, 
            double centerX, double centerY, double radiusSquared) {
        return IntersectionGend.testRayCircle(originX, originY, dirX, dirY, centerX, centerY, radiusSquared);
    }

    /**
     * Test whether the ray intersects the circle. Use a unit direction and pass the squared
     * radius. A tangent ray counts as a miss. A ray that starts inside counts as a hit.
     * <p>
     * See <a href="http://www.scratchapixel.com/lessons/3d-basic-rendering/minimal-ray-tracer-rendering-simple-shapes/ray-sphere-intersection">Ray-sphere intersection</a>.
     * <p>
     * Valid input: {@code dir} must have unit length; {@code radiusSquared} must not be negative.
     *
     * @param origin the ray's origin
     * @param dir the ray's normalized direction
     * @param center the circle's center
     * @param radiusSquared the circle radius squared
     * @return <code>true</code> if the ray intersects the circle
     */
    public static boolean testRayCircle(Double2R origin, Double2R dir, Double2R center, double radiusSquared) {
        double[] originData = ((Double2Impl) origin).data;
        double[] dirData = ((Double2Impl) dir).data;
        double[] centerData = ((Double2Impl) center).data;
        return testRayCircle(originData[0], originData[1], dirData[0], dirData[1], centerData[0], centerData[1], radiusSquared);
    }

    /**
     * Find the near and far intersections of the ray with the axis-aligned rectangle. The
     * parameters use {@code p(t) = origin + t * dir}. The direction can have any nonzero length.
     * A single point of contact counts as a miss. A ray that starts inside counts as a hit. In
     * that case the near parameter is negative.
     * <p>
     * See <a href="https://dl.acm.org/citation.cfm?id=1198748">An Efficient and Robust Ray–Box Intersection</a>.
     * <p>
     * Valid input: {@code (dirX, dirY)} must be non-zero; {@code (minX, minY)} must not exceed
     * {@code (maxX, maxY)} in any component.
     *
     * @see #intersectRayAar(Double2R, Double2R, Double2R, Double2R, Double2)
     * @param originX the x coordinate of the ray's origin
     * @param originY the y coordinate of the ray's origin
     * @param dirX the x coordinate of the ray's direction
     * @param dirY the y coordinate of the ray's direction
     * @param minX the minimum x coordinate of the rectangle
     * @param minY the minimum y coordinate of the rectangle
     * @param maxX the maximum x coordinate of the rectangle
     * @param maxY the maximum y coordinate of the rectangle
     * @param result receives the near and far parameters on a hit
     * @return the entry side, or {@code -1} on a miss. If the ray starts inside, return
     *         the exit side at {@code result.y}. The side is one of {@link #AAR_SIDE_MINX},
     *         {@link #AAR_SIDE_MINY}, {@link #AAR_SIDE_MAXX} or {@link #AAR_SIDE_MAXY}
     */
    public static int intersectRayAar(double originX, double originY, double dirX, double dirY, 
            double minX, double minY, double maxX, double maxY, @Mutated Double2 result) {
        double invDirX = 1.0 / dirX, invDirY = 1.0 / dirY;
        double tMinX = (minX - originX) * invDirX, tMaxX = (maxX - originX) * invDirX;
        double tMinY = (minY - originY) * invDirY, tMaxY = (maxY - originY) * invDirY;
        double nearX = invDirX >= 0.0 ? tMinX : tMaxX, farX = invDirX >= 0.0 ? tMaxX : tMinX;
        double nearY = invDirY >= 0.0 ? tMinY : tMaxY, farY = invDirY >= 0.0 ? tMaxY : tMinY;
        double tNear = nearY > nearX || Double.isNaN(nearX) ? nearY : nearX;
        double tFar = farY < farX || Double.isNaN(farX) ? farY : farX;
        // A single grazing contact is a miss, as in testRayAar.
        if (!(tNear < tFar && tFar >= 0.0))
            return OUTSIDE;
        result.set(tNear, tFar);
        // Use the slab that supplied the entry (exit for an inside origin).
        // Reconstructing origin + t * dir can lose the hit coordinate for a
        // distant ray. Keep the corner tie order, including a ray along a
        // side, where that side's parameter is 0 * infinity.
        double tSide = tNear >= 0.0 ? tNear : tFar;
        if (tSide == tMinX || Double.isNaN(tMinX))
            return AAR_SIDE_MINX;
        if (tSide == tMinY || Double.isNaN(tMinY))
            return AAR_SIDE_MINY;
        if (tSide == tMaxX || Double.isNaN(tMaxX))
            return AAR_SIDE_MAXX;
        return AAR_SIDE_MAXY;
    }

    /**
     * Find the near and far intersections of the ray with the axis-aligned rectangle. The
     * parameters use {@code p(t) = origin + t * dir}. The direction can have any nonzero length.
     * A single point of contact counts as a miss. A ray that starts inside counts as a hit. In
     * that case the near parameter is negative.
     * <p>
     * See <a href="https://dl.acm.org/citation.cfm?id=1198748">An Efficient and Robust Ray–Box Intersection</a>.
     * <p>
     * Valid input: {@code dir} must be non-zero; {@code min} must not exceed {@code max} in any
     * component.
     *
     * @see #intersectRayAar(double, double, double, double, double, double, double, double, Double2)
     * @param origin the ray's origin
     * @param dir the ray's direction
     * @param min the minimum corner of the axis-aligned rectangle
     * @param max the maximum corner of the axis-aligned rectangle
     * @param result receives the near and far parameters on a hit
     * @return the entry side, or {@code -1} on a miss. If the ray starts inside, return
     *         the exit side at {@code result.y}. The side is one of {@link #AAR_SIDE_MINX},
     *         {@link #AAR_SIDE_MINY}, {@link #AAR_SIDE_MAXX} or {@link #AAR_SIDE_MAXY}
     */
    public static int intersectRayAar(Double2R origin, Double2R dir, Double2R min, Double2R max, @Mutated Double2 result) {
        double[] originData = ((Double2Impl) origin).data;
        double[] dirData = ((Double2Impl) dir).data;
        double[] minData = ((Double2Impl) min).data;
        double[] maxData = ((Double2Impl) max).data;
        return intersectRayAar(originData[0], originData[1], dirData[0], dirData[1], minData[0], minData[1], maxData[0], maxData[1], result);
    }

    /**
     * Classify the intersection of the line segment with the axis-aligned rectangle. Store the
     * near and far parameters for {@code p(t) = p0 + t * (p1 - p0)}. An endpoint on the boundary
     * counts as a hit. For grazing contact between endpoints, rounding can affect the result. If
     * only one endpoint is inside, both parameters equal the crossing time. For a segment
     * entirely inside, the entry and exit can lie outside {@code [0, 1]}.
     * <p>
     * See <a href="https://dl.acm.org/citation.cfm?id=1198748">An Efficient and Robust Ray–Box Intersection</a>.
     * <p>
     * Valid input: {@code (minX, minY)} must not exceed {@code (maxX, maxY)} in any component.
     *
     * @see #intersectLineSegmentAar(Double2R, Double2R, Double2R, Double2R, Double2)
     * @param p0X the x coordinate of the first endpoint
     * @param p0Y the y coordinate of the first endpoint
     * @param p1X the x coordinate of the second endpoint
     * @param p1Y the y coordinate of the second endpoint
     * @param minX the minimum x coordinate of the rectangle
     * @param minY the minimum y coordinate of the rectangle
     * @param maxX the maximum x coordinate of the rectangle
     * @param maxY the maximum y coordinate of the rectangle
     * @param result receives the near and far parameters on a hit
     * @return {@link #INSIDE}, {@link #OUTSIDE}, {@link #ONE_INTERSECTION} or
     *         {@link #TWO_INTERSECTION}
     */
    public static int intersectLineSegmentAar(double p0X, double p0Y, double p1X, double p1Y,
            double minX, double minY, double maxX, double maxY, @Mutated Double2 result) {
        return IntersectionGend.intersectLineSegmentAar(p0X, p0Y, p1X, p1Y, minX, minY, maxX, maxY, result);
    }

    /**
     * Classify the intersection of the line segment with the axis-aligned rectangle. Store the
     * near and far parameters for {@code p(t) = p0 + t * (p1 - p0)}. An endpoint on the boundary
     * counts as a hit. For grazing contact between endpoints, rounding can affect the result. If
     * only one endpoint is inside, both parameters equal the crossing time. For a segment
     * entirely inside, the entry and exit can lie outside {@code [0, 1]}.
     * <p>
     * See <a href="https://dl.acm.org/citation.cfm?id=1198748">An Efficient and Robust Ray–Box Intersection</a>.
     * <p>
     * Valid input: {@code min} must not exceed {@code max} in any component.
     *
     * @see #intersectLineSegmentAar(double, double, double, double, double, double, double, double, Double2)
     * @param p0 the line segment's first endpoint
     * @param p1 the line segment's second endpoint
     * @param min the minimum corner of the axis-aligned rectangle
     * @param max the maximum corner of the axis-aligned rectangle
     * @param result receives the near and far parameters on a hit
     * @return {@link #INSIDE}, {@link #OUTSIDE}, {@link #ONE_INTERSECTION} or
     *         {@link #TWO_INTERSECTION}
     */
    public static int intersectLineSegmentAar(Double2R p0, Double2R p1, Double2R min, Double2R max, @Mutated Double2 result) {
        double[] p0Data = ((Double2Impl) p0).data;
        double[] p1Data = ((Double2Impl) p1).data;
        double[] minData = ((Double2Impl) min).data;
        double[] maxData = ((Double2Impl) max).data;
        return intersectLineSegmentAar(p0Data[0], p0Data[1], p1Data[0], p1Data[1], minData[0], minData[1], maxData[0], maxData[1], result);
    }

    /**
     * Test whether the ray intersects the axis-aligned rectangle. The direction can have any
     * nonzero length. A single point of contact counts as a miss. A ray that starts inside counts
     * as a hit.
     * <p>
     * See <a href="https://dl.acm.org/citation.cfm?id=1198748">An Efficient and Robust Ray–Box Intersection</a>.
     * <p>
     * Valid input: {@code (minX, minY)} must not exceed {@code (maxX, maxY)} in any component.
     *
     * @see #testRayAar(Double2R, Double2R, Double2R, Double2R)
     * @param originX the x coordinate of the ray's origin
     * @param originY the y coordinate of the ray's origin
     * @param dirX the x coordinate of the ray's direction
     * @param dirY the y coordinate of the ray's direction
     * @param minX the minimum x coordinate of the rectangle
     * @param minY the minimum y coordinate of the rectangle
     * @param maxX the maximum x coordinate of the rectangle
     * @param maxY the maximum y coordinate of the rectangle
     * @return <code>true</code> if the ray intersects the axis-aligned rectangle
     */
    public static boolean testRayAar(double originX, double originY, double dirX, double dirY, double minX, double minY, double maxX, double maxY) {
        return IntersectionGend.testRayAar(originX, originY, dirX, dirY, minX, minY, maxX, maxY);
    }

    /**
     * Test whether the ray intersects the axis-aligned rectangle. The direction can have any
     * nonzero length. A single point of contact counts as a miss. A ray that starts inside counts
     * as a hit.
     * <p>
     * See <a href="https://dl.acm.org/citation.cfm?id=1198748">An Efficient and Robust Ray–Box Intersection</a>.
     * <p>
     * Valid input: {@code min} must not exceed {@code max} in any component.
     *
     * @see #testRayAar(double, double, double, double, double, double, double, double)
     * @param origin the ray's origin
     * @param dir the ray's direction
     * @param min the minimum corner of the axis-aligned rectangle
     * @param max the maximum corner of the axis-aligned rectangle
     * @return <code>true</code> if the ray intersects the axis-aligned rectangle
     */
    public static boolean testRayAar(Double2R origin, Double2R dir, Double2R min, Double2R max) {
        double[] originData = ((Double2Impl) origin).data;
        double[] dirData = ((Double2Impl) dir).data;
        double[] minData = ((Double2Impl) min).data;
        double[] maxData = ((Double2Impl) max).data;
        return testRayAar(originData[0], originData[1], dirData[0], dirData[1], minData[0], minData[1], maxData[0], maxData[1]);
    }

    /**
     * Test whether the point lies inside the triangle. Interior points work with either winding.
     * Points on the boundary count as inside only with counterclockwise winding (x right, y up).
     * For collinear vertices, every point on their line passes. If all three vertices coincide,
     * every point passes.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param pX the x coordinate of the point
     * @param pY the y coordinate of the point
     * @param v0X the x coordinate of the first vertex of the triangle
     * @param v0Y the y coordinate of the first vertex of the triangle
     * @param v1X the x coordinate of the second vertex of the triangle
     * @param v1Y the y coordinate of the second vertex of the triangle
     * @param v2X the x coordinate of the third vertex of the triangle
     * @param v2Y the y coordinate of the third vertex of the triangle
     * @return <code>true</code> if the point lies inside the triangle
     */
    public static boolean testPointTriangle(double pX, double pY, double v0X, double v0Y, double v1X, double v1Y, double v2X, double v2Y) {
        return IntersectionGend.testPointTriangle(pX, pY, v0X, v0Y, v1X, v1Y, v2X, v2Y);
    }

    /**
     * Test whether the point lies inside the triangle. Interior points work with either winding.
     * Points on the boundary count as inside only with counterclockwise winding (x right, y up).
     * For collinear vertices, every point on their line passes. If all three vertices coincide,
     * every point passes.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param point the point
     * @param v0 the first vertex of the triangle
     * @param v1 the second vertex of the triangle
     * @param v2 the third vertex of the triangle
     * @return <code>true</code> if the point lies inside the triangle
     */
    public static boolean testPointTriangle(Double2R point, Double2R v0, Double2R v1, Double2R v2) {
        double[] pointData = ((Double2Impl) point).data;
        double[] v0Data = ((Double2Impl) v0).data;
        double[] v1Data = ((Double2Impl) v1).data;
        double[] v2Data = ((Double2Impl) v2).data;
        return testPointTriangle(pointData[0], pointData[1], v0Data[0], v0Data[1], v1Data[0], v1Data[1], v2Data[0], v2Data[1]);
    }

    /**
     * Test whether the point lies inside the axis-aligned rectangle.
     * <p>
     * Valid input: {@code (minX, minY)} must not exceed {@code (maxX, maxY)} in any component.
     *
     * @param pX the x coordinate of the point
     * @param pY the y coordinate of the point
     * @param minX the minimum x coordinate of the rectangle
     * @param minY the minimum y coordinate of the rectangle
     * @param maxX the maximum x coordinate of the rectangle
     * @param maxY the maximum y coordinate of the rectangle
     * @return <code>true</code> if the point lies inside the axis-aligned rectangle
     */
    public static boolean testPointAar(double pX, double pY, double minX, double minY, double maxX, double maxY) {
        return IntersectionGend.testPointAar(pX, pY, minX, minY, maxX, maxY);
    }

    /**
     * Test whether the point lies inside the circle.
     * <p>
     * Valid input: {@code radiusSquared} must not be negative.
     *
     * @param pX the x coordinate of the point
     * @param pY the y coordinate of the point
     * @param centerX the x coordinate of the circle's center
     * @param centerY the y coordinate of the circle's center
     * @param radiusSquared the squared radius of the circle
     * @return <code>true</code> if the point lies inside the circle
     */
    public static boolean testPointCircle(double pX, double pY, double centerX, double centerY, double radiusSquared) {
        return IntersectionGend.testPointCircle(pX, pY, centerX, centerY, radiusSquared);
    }

    /**
     * Test whether the circle intersects the triangle. Supply the vertices in counterclockwise
     * order.
     * <p>
     * See <a href="http://www.phatcode.net/articles.php?id=459">http://www.phatcode.net/</a>.
     * <p>
     * Valid input: {@code radiusSquared} must not be negative; {@code (v0X, v0Y)},
     * {@code (v1X, v1Y)} and {@code (v2X, v2Y)} must be in counter-clockwise order.
     *
     * @param centerX the x coordinate of the circle's center
     * @param centerY the y coordinate of the circle's center
     * @param radiusSquared the squared radius of the circle
     * @param v0X the x coordinate of the first vertex of the triangle
     * @param v0Y the y coordinate of the first vertex of the triangle
     * @param v1X the x coordinate of the second vertex of the triangle
     * @param v1Y the y coordinate of the second vertex of the triangle
     * @param v2X the x coordinate of the third vertex of the triangle
     * @param v2Y the y coordinate of the third vertex of the triangle
     * @return <code>true</code> if the circle intersects the triangle
     */
    public static boolean testCircleTriangle(double centerX, double centerY, double radiusSquared, double v0X, double v0Y, double v1X, double v1Y, double v2X, double v2Y) {
        return IntersectionGend.testCircleTriangle(centerX, centerY, radiusSquared, v0X, v0Y, v1X, v1Y, v2X, v2Y);
    }

    /**
     * Test whether the circle intersects the triangle. Supply the vertices in counterclockwise
     * order.
     * <p>
     * See <a href="http://www.phatcode.net/articles.php?id=459">http://www.phatcode.net/</a>.
     * <p>
     * Valid input: {@code radiusSquared} must not be negative; {@code v0}, {@code v1} and
     * {@code v2} must be in counter-clockwise order.
     *
     * @param center the circle's center
     * @param radiusSquared the squared radius of the circle
     * @param v0 the first vertex of the triangle
     * @param v1 the second vertex of the triangle
     * @param v2 the third vertex of the triangle
     * @return <code>true</code> if the circle intersects the triangle
     */
    public static boolean testCircleTriangle(Double2R center, double radiusSquared, Double2R v0, Double2R v1, Double2R v2) {
        double[] centerData = ((Double2Impl) center).data;
        double[] v0Data = ((Double2Impl) v0).data;
        double[] v1Data = ((Double2Impl) v1).data;
        double[] v2Data = ((Double2Impl) v2).data;
        return testCircleTriangle(centerData[0], centerData[1], radiusSquared, v0Data[0], v0Data[1], v1Data[0], v1Data[1], v2Data[0], v2Data[1]);
    }

    /**
     * Find the closest point where the ray meets the polygon and store it in {@code p}. The edge
     * index identifies its first vertex. The next index wraps to zero after the last vertex.
     * <p>
     * A ray starting inside the polygon always hits an edge, even if it passes through a shared
     * vertex. A collinear edge does not count, but its nearer vertex counts as an endpoint of an
     * adjacent edge.
     * <p>
     * Valid input: {@code (dirX, dirY)} must be non-zero.
     *
     * @param verticesXY the sequence of <code>(x, y)</code> coordinate pairs of all
     *         vertices of the polygon
     * @param originX the x coordinate of the ray's origin
     * @param originY the y coordinate of the ray's origin
     * @param dirX the x coordinate of the ray's direction
     * @param dirY the y coordinate of the ray's direction
     * @param p receives the intersection point
     * @return the index of the first vertex of the edge the ray hits, or {@code -1} on a
     *         miss
     */
    public static int intersectPolygonRay(double[] verticesXY, double originX, double originY, double dirX, double dirY, @Mutated Double2 p) {
        int count = verticesXY.length >> 1;
        if (count == 0) return -1; // no vertices, no edge to hit
        // The vertices are taken from the origin, and the sign of dir x vertex tells on which side of the ray's line
        // each of them lies. The line meets an edge whose ends are not on the same side (an edge along the ray has both
        // on the line and does not count). Two edges have the same side for their common vertex, so no ray gets through
        // between them, as it did where the parameter along the edge, a rounded quotient, decided.
        double aX = verticesXY[(count - 1) << 1] - originX, aY = verticesXY[((count - 1) << 1) + 1] - originY;
        double aSide = dirX * aY - dirY * aX, nearestT = Double.POSITIVE_INFINITY;
        int edgeIndex = -1;
        for (int i = 0; i < count; i++) {
            double bX = verticesXY[i << 1] - originX, bY = verticesXY[(i << 1) + 1] - originY;
            double bSide = dirX * bY - dirY * bX;
            if (aSide * bSide <= 0.0 && aSide != bSide) {
                double t = (aX * bY - aY * bX) / (bSide - aSide);
                if (t >= 0.0 && t < nearestT) {
                    edgeIndex = (i - 1 + count) % count;
                    nearestT = t;
                }
            }
            aX = bX;
            aY = bY;
            aSide = bSide;
        }
        // (after the last vertex was read: p may be one of them)
        if (edgeIndex != -1) p.set(originX + nearestT * dirX, originY + nearestT * dirY);
        return edgeIndex;
    }

    /**
     * Find the closest point where the ray meets the polygon and store it in {@code p}. The edge
     * index identifies its first vertex. The next index wraps to zero after the last vertex.
     * <p>
     * A ray starting inside the polygon always hits an edge, even if it passes through a shared
     * vertex. A collinear edge does not count, but its nearer vertex counts as an endpoint of an
     * adjacent edge.
     * <p>
     * Valid input: {@code (dirX, dirY)} must be non-zero.
     *
     * @param vertices the sequence of <code>(x, y)</code> coordinate pairs of all
     *         vertices of the polygon
     * @param originX the x coordinate of the ray's origin
     * @param originY the y coordinate of the ray's origin
     * @param dirX the x coordinate of the ray's direction
     * @param dirY the y coordinate of the ray's direction
     * @param p receives the intersection point
     * @return the index of the first vertex of the edge the ray hits, or {@code -1} on a
     *         miss
     */
    public static int intersectPolygonRay(Double2R[] vertices, double originX, double originY, double dirX, double dirY, @Mutated Double2 p) {
        int count = vertices.length;
        if (count == 0) return -1; // no vertices, no edge to hit
        // The vertices are taken from the origin, and the sign of dir x vertex tells on which side of the ray's line
        // each of them lies. The line meets an edge whose ends are not on the same side (an edge along the ray has both
        // on the line and does not count). Two edges have the same side for their common vertex, so no ray gets through
        // between them, as it did where the parameter along the edge, a rounded quotient, decided.
        double aX = ((Double2Impl) vertices[count - 1]).data[0] - originX, aY = ((Double2Impl) vertices[count - 1]).data[1] - originY;
        double aSide = dirX * aY - dirY * aX, nearestT = Double.POSITIVE_INFINITY;
        int edgeIndex = -1;
        for (int i = 0; i < count; i++) {
            double bX = ((Double2Impl) vertices[i]).data[0] - originX, bY = ((Double2Impl) vertices[i]).data[1] - originY;
            double bSide = dirX * bY - dirY * bX;
            if (aSide * bSide <= 0.0 && aSide != bSide) {
                double t = (aX * bY - aY * bX) / (bSide - aSide);
                if (t >= 0.0 && t < nearestT) {
                    edgeIndex = (i - 1 + count) % count;
                    nearestT = t;
                }
            }
            aX = bX;
            aY = bY;
            aSide = bSide;
        }
        // (after the last vertex was read: p may be one of them)
        if (edgeIndex != -1) p.set(originX + nearestT * dirX, originY + nearestT * dirY);
        return edgeIndex;
    }

    /**
     * Find the intersection of two lines, each defined by two points.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param ps1x the x coordinate of the first point on the first line
     * @param ps1y the y coordinate of the first point on the first line
     * @param pe1x the x coordinate of the second point on the first line
     * @param pe1y the y coordinate of the second point on the first line
     * @param ps2x the x coordinate of the first point on the second line
     * @param ps2y the y coordinate of the first point on the second line
     * @param pe2x the x coordinate of the second point on the second line
     * @param pe2y the y coordinate of the second point on the second line
     * @param p receives the intersection point
     * @return <code>true</code> if the two lines intersect
     */
    public static boolean intersectLineLine(double ps1x, double ps1y, double pe1x, double pe1y, double ps2x, double ps2y, double pe2x, double pe2y, @Mutated Double2 p) {
        return IntersectionGend.intersectLineLine(ps1x, ps1y, pe1x, pe1y, ps2x, ps2y, pe2x, pe2y, p);
    }

    private static boolean separatingAxis(Double2R[] v1s, Double2R[] v2s, double aX, double aY) {
        double minA = Double.POSITIVE_INFINITY, maxA = Double.NEGATIVE_INFINITY;
        double minB = Double.POSITIVE_INFINITY, maxB = Double.NEGATIVE_INFINITY;
        int maxLen = Math.max(v1s.length, v2s.length);
        /* Project both polygons on axis */
        for (int k = 0; k < maxLen; k++) {
            if (k < v1s.length) {
                Double2R v1 = v1s[k];
                double d = ((Double2Impl) v1).data[0] * aX + ((Double2Impl) v1).data[1] * aY;
                if (d < minA) minA = d;
                if (d > maxA) maxA = d;
            }
            if (k < v2s.length) {
                Double2R v2 = v2s[k];
                double d = ((Double2Impl) v2).data[0] * aX + ((Double2Impl) v2).data[1] * aY;
                if (d < minB) minB = d;
                if (d > maxB) maxB = d;
            }
            /* Early-out if overlap found */
            if (minA <= maxB && minB <= maxA) {
                return false;
            }
        }
        return true;
    }

    /**
     * Test two convex polygons for intersection using their edge normals as separating axes. A
     * concave polygon can give a false positive if no edge is parallel to a separating line.
     * <p>
     * The test also handles points, line segments and collinear vertices. An empty array
     * intersects nothing.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param v1s the vertices of the first polygon
     * @param v2s the vertices of the second polygon
     * @return <code>true</code> if the polygons intersect
     */
    public static boolean testPolygonPolygon(Double2R[] v1s, Double2R[] v2s) {
        /* A polygon without vertices intersects nothing */
        if (v1s.length == 0 || v2s.length == 0)
            return false;
        /* Try to find a separating axis using the first polygon's edges */
        for (int i = 0, j = v1s.length - 1; i < v1s.length; j = i, i++) {
            Double2R s = v1s[i], t = v1s[j];
            if (separatingAxis(v1s, v2s, ((Double2Impl) s).data[1] - ((Double2Impl) t).data[1], ((Double2Impl) t).data[0] - ((Double2Impl) s).data[0]))
                return false;
        }
        /* Try to find a separating axis using the second polygon's edges */
        for (int i = 0, j = v2s.length - 1; i < v2s.length; j = i, i++) {
            Double2R s = v2s[i], t = v2s[j];
            if (separatingAxis(v1s, v2s, ((Double2Impl) s).data[1] - ((Double2Impl) t).data[1], ((Double2Impl) t).data[0] - ((Double2Impl) s).data[0]))
                return false;
        }
        /*
         * A polygon without area - a point, a segment, collinear vertices - has no edge normal
         * across its own extent (a zero-length edge gives the zero axis, on which everything
         * overlaps): its edge directions separate it along its line too, and two such polygons
         * also by the axis joining them (two distinct points).
         */
        boolean flat1 = isFlat(v1s), flat2 = isFlat(v2s);
        if (flat1)
            for (int i = 0, j = v1s.length - 1; i < v1s.length; j = i, i++) {
                Double2R s = v1s[i], t = v1s[j];
                if (separatingAxis(v1s, v2s, ((Double2Impl) t).data[0] - ((Double2Impl) s).data[0], ((Double2Impl) t).data[1] - ((Double2Impl) s).data[1]))
                    return false;
            }
        if (flat2)
            for (int i = 0, j = v2s.length - 1; i < v2s.length; j = i, i++) {
                Double2R s = v2s[i], t = v2s[j];
                if (separatingAxis(v1s, v2s, ((Double2Impl) t).data[0] - ((Double2Impl) s).data[0], ((Double2Impl) t).data[1] - ((Double2Impl) s).data[1]))
                    return false;
            }
        if (flat1 && flat2) {
            Double2R p = v1s[0], q = v2s[0];
            if (separatingAxis(v1s, v2s, ((Double2Impl) q).data[0] - ((Double2Impl) p).data[0], ((Double2Impl) q).data[1] - ((Double2Impl) p).data[1]))
                return false;
        }
        return true;
    }

    /**
     * A polygon with zero signed area reduces to a point, a segment or collinear vertices.
     */
    private static boolean isFlat(Double2R[] vs) {
        double area2 = 0;
        for (int i = 0, j = vs.length - 1; i < vs.length; j = i, i++)
            area2 += ((Double2Impl) vs[j]).data[0] * ((Double2Impl) vs[i]).data[1] - ((Double2Impl) vs[i]).data[0] * ((Double2Impl) vs[j]).data[1];
        return area2 == 0;
    }

    // ──────────────────────────────────────────────────────────────────────
    //  3-D point-in-volume and AABB containment tests.
    //
    //  Not part of JOML 1's Intersectiond surface (which has only 2-D
    //  testPointAar / testPointCircle), but the natural 3-D analogs.
    // ──────────────────────────────────────────────────────────────────────

    /**
     * Test whether the point is inside the axis-aligned box or on its boundary.
     * <p>
     * Valid input: {@code (minX, minY, minZ)} must not exceed {@code (maxX, maxY, maxZ)} in any
     * component.
     *
     * @return {@code true} if the point is contained in the AABB
     */
    public static boolean testPointAabb(double pX, double pY, double pZ,
            double minX, double minY, double minZ,
            double maxX, double maxY, double maxZ) {
        return IntersectionGend.testPointAabb(pX, pY, pZ, minX, minY, minZ, maxX, maxY, maxZ);
    }

    /**
     * Test whether the point is inside the axis-aligned box or on its boundary.
     * <p>
     * Valid input: {@code min} must not exceed {@code max} in any component.
     */
    public static boolean testPointAabb(Double3R point, Double3R min, Double3R max) {
        double[] pointData = ((Double3Impl) point).data;
        double[] minData = ((Double3Impl) min).data;
        double[] maxData = ((Double3Impl) max).data;
        return testPointAabb(pointData[0], pointData[1], pointData[2],
                minData[0], minData[1], minData[2], maxData[0], maxData[1], maxData[2]);
    }

    /**
     * Test whether the point is inside the axis-aligned box or on its boundary.
     * <p>
     * Valid input: the minimum corner of {@code aabb} must not exceed the maximum corner of
     * {@code aabb} in any component.
     */
    public static boolean testPointAabb(Double3R point, DoubleAABBR aabb) {
        double[] pointData = ((Double3Impl) point).data;
        double[] aabbData = ((DoubleAABBImpl) aabb).data;
        return testPointAabb(pointData[0], pointData[1], pointData[2],
                aabbData[0], aabbData[1], aabbData[2], aabbData[3], aabbData[4], aabbData[5]);
    }

    /**
     * Test whether the point is inside the sphere or on its surface. Pass the squared radius.
     * <p>
     * Valid input: {@code radiusSquared} must not be negative.
     *
     * @return {@code true} if the point is contained in the sphere
     */
    public static boolean testPointSphere(double pX, double pY, double pZ,
            double centerX, double centerY, double centerZ, double radiusSquared) {
        return IntersectionGend.testPointSphere(pX, pY, pZ, centerX, centerY, centerZ, radiusSquared);
    }

    /**
     * Test whether the point is inside the sphere or on its surface. Pass the squared radius.
     * <p>
     * Valid input: {@code radiusSquared} must not be negative.
     */
    public static boolean testPointSphere(Double3R point, Double3R center, double radiusSquared) {
        double[] pointData = ((Double3Impl) point).data;
        double[] centerData = ((Double3Impl) center).data;
        return testPointSphere(pointData[0], pointData[1], pointData[2],
                centerData[0], centerData[1], centerData[2], radiusSquared);
    }

    /**
     * Test whether the point is inside the sphere or on its surface.
     * <p>
     * Valid input: the radius of {@code sphere} must not be negative.
     */
    public static boolean testPointSphere(Double3R point, DoubleSphereR sphere) {
        double[] pointData = ((Double3Impl) point).data;
        double[] sphereData = ((DoubleSphereImpl) sphere).data;
        return testPointSphere(pointData[0], pointData[1], pointData[2],
                sphereData[0], sphereData[1], sphereData[2], sphereData[3] * sphereData[3]);
    }

    /**
     * Test whether the outer box contains the entire inner box. The boxes may touch along the
     * boundary.
     * <p>
     * Valid input: {@code (oMinX, oMinY, oMinZ)} must not exceed {@code (oMaxX, oMaxY, oMaxZ)} in
     * any component; {@code (iMinX, iMinY, iMinZ)} must not exceed {@code (iMaxX, iMaxY, iMaxZ)}
     * in any component.
     *
     * @see #testAabbAabbContains(Double3R, Double3R, Double3R, Double3R)
     * @param oMinX the x coordinate of the minimum corner of the outer axis-aligned box
     * @param oMinY the y coordinate of the minimum corner of the outer axis-aligned box
     * @param oMinZ the z coordinate of the minimum corner of the outer axis-aligned box
     * @param oMaxX the x coordinate of the maximum corner of the outer axis-aligned box
     * @param oMaxY the y coordinate of the maximum corner of the outer axis-aligned box
     * @param oMaxZ the z coordinate of the maximum corner of the outer axis-aligned box
     * @param iMinX the x coordinate of the minimum corner of the inner axis-aligned box
     * @param iMinY the y coordinate of the minimum corner of the inner axis-aligned box
     * @param iMinZ the z coordinate of the minimum corner of the inner axis-aligned box
     * @param iMaxX the x coordinate of the maximum corner of the inner axis-aligned box
     * @param iMaxY the y coordinate of the maximum corner of the inner axis-aligned box
     * @param iMaxZ the z coordinate of the maximum corner of the inner axis-aligned box
     * @return <code>true</code> if the inner axis-aligned box is completely contained in
     *         the outer axis-aligned box
     */
    public static boolean testAabbAabbContains(
            double oMinX, double oMinY, double oMinZ, double oMaxX, double oMaxY, double oMaxZ,
            double iMinX, double iMinY, double iMinZ, double iMaxX, double iMaxY, double iMaxZ) {
        return IntersectionGend.testAabbAabbContains(oMinX, oMinY, oMinZ, oMaxX, oMaxY, oMaxZ,
                iMinX, iMinY, iMinZ, iMaxX, iMaxY, iMaxZ);
    }

    /**
     * Test whether the outer box contains the entire inner box. The boxes may touch along the
     * boundary.
     * <p>
     * Valid input: {@code oMin} must not exceed {@code oMax} in any component; {@code iMin} must
     * not exceed {@code iMax} in any component.
     */
    public static boolean testAabbAabbContains(Double3R oMin, Double3R oMax, Double3R iMin, Double3R iMax) {
        double[] oMinData = ((Double3Impl) oMin).data;
        double[] oMaxData = ((Double3Impl) oMax).data;
        double[] iMinData = ((Double3Impl) iMin).data;
        double[] iMaxData = ((Double3Impl) iMax).data;
        return testAabbAabbContains(
                oMinData[0], oMinData[1], oMinData[2], oMaxData[0], oMaxData[1], oMaxData[2],
                iMinData[0], iMinData[1], iMinData[2], iMaxData[0], iMaxData[1], iMaxData[2]);
    }

    /**
     * Test whether the outer box contains the entire inner box. The boxes may touch along the
     * boundary.
     * <p>
     * Valid input: the minimum corner of {@code outer} must not exceed the maximum corner of
     * {@code outer} in any component; the minimum corner of {@code inner} must not exceed the
     * maximum corner of {@code inner} in any component.
     */
    public static boolean testAabbAabbContains(DoubleAABBR outer, DoubleAABBR inner) {
        double[] outerData = ((DoubleAABBImpl) outer).data;
        double[] innerData = ((DoubleAABBImpl) inner).data;
        return testAabbAabbContains(
                outerData[0], outerData[1], outerData[2], outerData[3], outerData[4], outerData[5],
                innerData[0], innerData[1], innerData[2], innerData[3], innerData[4], innerData[5]);
    }

}
