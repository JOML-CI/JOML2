// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2;
import org.joml2.internal.types.Float2Impl;
import org.joml2.internal.types.Float3Impl;
import org.joml2.internal.types.FloatAABBImpl;
import org.joml2.internal.types.FloatRayImpl;
import org.joml2.internal.types.FloatSphereImpl;

public class Intersectionf {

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
            float a, float b, float c, float d,
            float centerX, float centerY, float centerZ, float radius) {
        return IntersectionGenf.testPlaneSphere(a, b, c, d, centerX, centerY, centerZ, radius);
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
            float a, float b, float c, float d,
            float centerX, float centerY, float centerZ, float radius,
            @Mutated Float4 intersectionCenterAndRadius) {
        return IntersectionGenf.intersectPlaneSphere(a, b, c, d, centerX, centerY, centerZ, radius, intersectionCenterAndRadius);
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
            float a, float b, float c, float d,
            float cX, float cY, float cZ, float radius,
            float vX, float vY, float vZ,
            @Mutated Float4 pointAndTime) {
        return IntersectionGenf.intersectPlaneSweptSphere(a, b, c, d, cX, cY, cZ, radius, vX, vY, vZ, pointAndTime);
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
            float a, float b, float c, float d,
            float t0X, float t0Y, float t0Z, float r,
            float t1X, float t1Y, float t1Z) {
        return IntersectionGenf.testPlaneSweptSphere(a, b, c, d, t0X, t0Y, t0Z, r, t1X, t1Y, t1Z);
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
            float minX, float minY, float minZ,
            float maxX, float maxY, float maxZ,
            float a, float b, float c, float d) {
        return IntersectionGenf.testAabbPlane(minX, minY, minZ, maxX, maxY, maxZ, a, b, c, d);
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
    public static boolean testAabbPlane(Float3R min, Float3R max, float a, float b, float c, float d) {
        float[] minData = ((Float3Impl) min).data;
        float[] maxData = ((Float3Impl) max).data;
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
            float minXA, float minYA, float minZA,
            float maxXA, float maxYA, float maxZA,
            float minXB, float minYB, float minZB,
            float maxXB, float maxYB, float maxZB) {
        return IntersectionGenf.testAabbAabb(minXA, minYA, minZA, maxXA, maxYA, maxZA,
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
    public static boolean testAabbAabb(Float3R minA, Float3R maxA, Float3R minB, Float3R maxB) {
        float[] minAData = ((Float3Impl) minA).data;
        float[] maxAData = ((Float3Impl) maxA).data;
        float[] minBData = ((Float3Impl) minB).data;
        float[] maxBData = ((Float3Impl) maxB).data;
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
    public static boolean testAabbAabb(FloatAABBR aabb1, FloatAABBR aabb2) {
        float[] aabb1Data = ((FloatAABBImpl) aabb1).data;
        float[] aabb2Data = ((FloatAABBImpl) aabb2).data;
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
            float minXA, float minYA, float minZA,
            float maxXA, float maxYA, float maxZA,
            float velocityX, float velocityY, float velocityZ,
            float minXB, float minYB, float minZB,
            float maxXB, float maxYB, float maxZB) {
        return IntersectionGenf.testMovingAabbAabb(minXA, minYA, minZA, maxXA, maxYA, maxZA,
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
    public static boolean testMovingAabbAabb(Float3R minA, Float3R maxA, Float3R velocity, Float3R minB, Float3R maxB) {
        float[] minAData = ((Float3Impl) minA).data;
        float[] maxAData = ((Float3Impl) maxA).data;
        float[] velocityData = ((Float3Impl) velocity).data;
        float[] minBData = ((Float3Impl) minB).data;
        float[] maxBData = ((Float3Impl) maxB).data;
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
    public static boolean testMovingAabbAabb(FloatAABBR a, Float3R velocity, FloatAABBR b) {
        float[] aData = ((FloatAABBImpl) a).data;
        float[] velocityData = ((Float3Impl) velocity).data;
        float[] bData = ((FloatAABBImpl) b).data;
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
            Float3R b0c, Float3R b0uX, Float3R b0uY, Float3R b0uZ, Float3R b0hs,
            Float3R b1c, Float3R b1uX, Float3R b1uY, Float3R b1uZ, Float3R b1hs) {
                float[] b0cData = ((Float3Impl) b0c).data;
                float[] b0uXData = ((Float3Impl) b0uX).data;
                float[] b0uYData = ((Float3Impl) b0uY).data;
                float[] b0uZData = ((Float3Impl) b0uZ).data;
                float[] b0hsData = ((Float3Impl) b0hs).data;
                float[] b1cData = ((Float3Impl) b1c).data;
                float[] b1uXData = ((Float3Impl) b1uX).data;
                float[] b1uYData = ((Float3Impl) b1uY).data;
                float[] b1uZData = ((Float3Impl) b1uZ).data;
                float[] b1hsData = ((Float3Impl) b1hs).data;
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
     *         {@code 1e-5}
     * @return <code>true</code> if both boxes intersect
     */
    public static boolean testObOb(
            Float3R b0c, Float3R b0uX, Float3R b0uY, Float3R b0uZ, Float3R b0hs,
            Float3R b1c, Float3R b1uX, Float3R b1uY, Float3R b1uZ, Float3R b1hs, float epsilon) {
                float[] b0cData = ((Float3Impl) b0c).data;
                float[] b0uXData = ((Float3Impl) b0uX).data;
                float[] b0uYData = ((Float3Impl) b0uY).data;
                float[] b0uZData = ((Float3Impl) b0uZ).data;
                float[] b0hsData = ((Float3Impl) b0hs).data;
                float[] b1cData = ((Float3Impl) b1c).data;
                float[] b1uXData = ((Float3Impl) b1uX).data;
                float[] b1uYData = ((Float3Impl) b1uY).data;
                float[] b1uZData = ((Float3Impl) b1uZ).data;
                float[] b1hsData = ((Float3Impl) b1hs).data;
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
            float b0cX, float b0cY, float b0cZ, float b0uXx, float b0uXy, float b0uXz, float b0uYx, float b0uYy, float b0uYz, float b0uZx, float b0uZy, float b0uZz, float b0hsX, float b0hsY, float b0hsZ,
            float b1cX, float b1cY, float b1cZ, float b1uXx, float b1uXy, float b1uXz, float b1uYx, float b1uYy, float b1uYz, float b1uZx, float b1uZy, float b1uZz, float b1hsX, float b1hsY, float b1hsZ) {
        return IntersectionGenf.testObOb(b0cX, b0cY, b0cZ, b0uXx, b0uXy, b0uXz, b0uYx, b0uYy, b0uYz, b0uZx, b0uZy, b0uZz, b0hsX, b0hsY, b0hsZ, b1cX, b1cY, b1cZ, b1uXx, b1uXy, b1uXz, b1uYx, b1uYy, b1uYz, b1uZx, b1uZy, b1uZz, b1hsX, b1hsY, b1hsZ);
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
     *         {@code 1e-5}
     * @return <code>true</code> if both boxes intersect
     */
    public static boolean testObOb(
            float b0cX, float b0cY, float b0cZ, float b0uXx, float b0uXy, float b0uXz, float b0uYx, float b0uYy, float b0uYz, float b0uZx, float b0uZy, float b0uZz, float b0hsX, float b0hsY, float b0hsZ,
            float b1cX, float b1cY, float b1cZ, float b1uXx, float b1uXy, float b1uXz, float b1uYx, float b1uYy, float b1uYz, float b1uZx, float b1uZy, float b1uZz, float b1hsX, float b1hsY, float b1hsZ, float epsilon) {
        return IntersectionGenf.testObOb(b0cX, b0cY, b0cZ, b0uXx, b0uXy, b0uXz, b0uYx, b0uYy, b0uYz, b0uZx, b0uZy, b0uZz, b0hsX, b0hsY, b0hsZ, b1cX, b1cY, b1cZ, b1uXx, b1uXy, b1uXz, b1uYx, b1uYy, b1uYz, b1uZx, b1uZy, b1uZz, b1hsX, b1hsY, b1hsZ, epsilon);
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
            float aX, float aY, float aZ, float radiusSquaredA,
            float bX, float bY, float bZ, float radiusSquaredB,
            @Mutated Float4 centerAndRadiusOfIntersectionCircle) {
        return IntersectionGenf.intersectSphereSphere(aX, aY, aZ, radiusSquaredA, bX, bY, bZ, radiusSquaredB, centerAndRadiusOfIntersectionCircle);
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
    public static boolean intersectSphereSphere(Float3R centerA, float radiusSquaredA, Float3R centerB, float radiusSquaredB, @Mutated Float4 centerAndRadiusOfIntersectionCircle) {
        float[] centerAData = ((Float3Impl) centerA).data;
        float[] centerBData = ((Float3Impl) centerB).data;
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
    public static boolean intersectSphereSphere(FloatSphereR sphereA, FloatSphereR sphereB, @Mutated Float4 centerAndRadiusOfIntersectionCircle) {
        float[] sphereAData = ((FloatSphereImpl) sphereA).data;
        float[] sphereBData = ((FloatSphereImpl) sphereB).data;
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
            float sX, float sY, float sZ, float sR,
            float v0X, float v0Y, float v0Z,
            float v1X, float v1Y, float v1Z,
            float v2X, float v2Y, float v2Z,
            @Mutated Float3 result) {
                float[] resultData = ((Float3Impl) result).data;
        int closest = findClosestPointOnTriangle(v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, sX, sY, sZ, result);
        float vX = resultData[0] - sX, vY = resultData[1] - sY, vZ = resultData[2] - sZ;
        float dot = vX * vX + vY * vY + vZ * vZ;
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
            float aX, float aY, float aZ, float radiusSquaredA,
            float bX, float bY, float bZ, float radiusSquaredB) {
        return IntersectionGenf.testSphereSphere(aX, aY, aZ, radiusSquaredA, bX, bY, bZ, radiusSquaredB);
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
    public static boolean testSphereSphere(Float3R centerA, float radiusSquaredA, Float3R centerB, float radiusSquaredB) {
        float[] centerAData = ((Float3Impl) centerA).data;
        float[] centerBData = ((Float3Impl) centerB).data;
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
    public static float distancePointPlane(float pointX, float pointY, float pointZ, float a, float b, float c, float d) {
        return IntersectionGenf.distancePointPlane(pointX, pointY, pointZ, a, b, c, d);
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
    public static float distancePointPlane(float pointX, float pointY, float pointZ,
            float v0X, float v0Y, float v0Z, float v1X, float v1Y, float v1Z, float v2X, float v2Y, float v2Z) {
        return IntersectionGenf.distancePointPlane(pointX, pointY, pointZ,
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
    public static float intersectRayPlane(float originX, float originY, float originZ, float dirX, float dirY, float dirZ,
            float pointX, float pointY, float pointZ, float normalX, float normalY, float normalZ, float epsilon) {
        return IntersectionGenf.intersectRayPlane(originX, originY, originZ, dirX, dirY, dirZ,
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
    public static float intersectRayPlane(Float3R origin, Float3R dir, Float3R point, Float3R normal, float epsilon) {
        float[] originData = ((Float3Impl) origin).data;
        float[] dirData = ((Float3Impl) dir).data;
        float[] pointData = ((Float3Impl) point).data;
        float[] normalData = ((Float3Impl) normal).data;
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
    public static float intersectRayPlane(float originX, float originY, float originZ, float dirX, float dirY, float dirZ,
            float a, float b, float c, float d, float epsilon) {
        float denom = a * dirX + b * dirY + c * dirZ;
        // Front-facing only, like the point/normal sibling: the direction must run
        // against the plane's normal by more than epsilon. The old `denom < epsilon`
        // accepted the whole (near-)parallel band [-epsilon, epsilon) and returned
        // a huge or infinite t for it.
        if (denom < -epsilon) {
            float t = -(a * originX + b * originY + c * originZ + d) / denom;
            if (t >= 0.0f)
                return t;
        }
        return -1.0f;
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
            float minX, float minY, float minZ,
            float maxX, float maxY, float maxZ,
            float centerX, float centerY, float centerZ, float radiusSquared) {
        return IntersectionGenf.testAabbSphere(minX, minY, minZ, maxX, maxY, maxZ, centerX, centerY, centerZ, radiusSquared);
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
    public static boolean testAabbSphere(Float3R min, Float3R max, Float3R center, float radiusSquared) {
        float[] minData = ((Float3Impl) min).data;
        float[] maxData = ((Float3Impl) max).data;
        float[] centerData = ((Float3Impl) center).data;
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
    public static boolean testAabbSphere(FloatAABBR aabb, FloatSphereR sphere) {
        float[] aabbData = ((FloatAABBImpl) aabb).data;
        float[] sphereData = ((FloatSphereImpl) sphere).data;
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
    public static Float3 findClosestPointOnPlane(float aX, float aY, float aZ, float nX, float nY, float nZ, float pX, float pY, float pZ, @Mutated Float3 result) {
        return IntersectionGenf.findClosestPointOnPlane(aX, aY, aZ, nX, nY, nZ, pX, pY, pZ, result);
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
    public static Float3 findClosestPointOnLineSegment(float aX, float aY, float aZ, float bX, float bY, float bZ, float pX, float pY, float pZ, @Mutated Float3 result) {
        return IntersectionGenf.findClosestPointOnLineSegment(aX, aY, aZ, bX, bY, bZ, pX, pY, pZ, result);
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
    public static float findClosestPointsLineSegments(
            float a0X, float a0Y, float a0Z, float a1X, float a1Y, float a1Z,
            float b0X, float b0Y, float b0Z, float b1X, float b1Y, float b1Z,
            @Mutated Float3 resultA, @Mutated Float3 resultB) {
                float[] resultAData = ((Float3Impl) resultA).data;
                float[] resultBData = ((Float3Impl) resultB).data;
        float d1x = a1X - a0X, d1y = a1Y - a0Y, d1z = a1Z - a0Z;
        float d2x = b1X - b0X, d2y = b1Y - b0Y, d2z = b1Z - b0Z;
        float rX = a0X - b0X, rY = a0Y - b0Y, rZ = a0Z - b0Z;
        float a = d1x * d1x + d1y * d1y + d1z * d1z;
        float e = d2x * d2x + d2y * d2y + d2z * d2z;
        float f = d2x * rX + d2y * rY + d2z * rZ;
        // Only a segment of exactly zero length is a point: the divisions by a and e
        // below are clamped to [0, 1], so however short a segment is, its closest
        // point stays on it. A threshold relative to the longer segment (1e-5 of its
        // length) moved the closest point by up to the whole short segment - 1.005
        // instead of 0.1 for a unit segment beside one 120000 long.
        float s, t;
        if (a == 0 && e == 0) {
            // Both segments degenerate into points
            resultA.set(a0X, a0Y, a0Z);
            resultB.set(b0X, b0Y, b0Z);
            return rX * rX + rY * rY + rZ * rZ;
        }
        if (a == 0) {
            // First segment degenerates into a point
            s = 0.0f;
            t = f / e;
            t = Math.min(Math.max(t, 0.0f), 1.0f);
        } else {
            float c = d1x * rX + d1y * rY + d1z * rZ;
            if (e == 0) {
                // Second segment degenerates into a point
                t = 0.0f;
                s = Math.min(Math.max(-c / a, 0.0f), 1.0f);
            } else {
                // The general nondegenerate case starts here
                float b = d1x * d2x + d1y * d2y + d1z * d2z;
                // a*e - b*b loses the whole denominator for nearly parallel lines.
                // With n = d1 x d2, the same ratio is ((d2 x r) . n) / (n . n).
                // Double keeps the products of float components exact and even the
                // squared cross of two segments a few ulps long in range.
                double nx = (double) d1y * d2z - (double) d1z * d2y;
                double ny = (double) d1z * d2x - (double) d1x * d2z;
                double nz = (double) d1x * d2y - (double) d1y * d2x;
                double denom = nx * nx + ny * ny + nz * nz;
                if (denom != 0.0) {
                    double mx = (double) d2y * rZ - (double) d2z * rY;
                    double my = (double) d2z * rX - (double) d2x * rZ;
                    double mz = (double) d2x * rY - (double) d2y * rX;
                    s = Math.min(Math.max((float) ((mx * nx + my * ny + mz * nz) / denom), 0.0f), 1.0f);
                } else
                    s = 0.0f;
                // Compute point on L2 closest to S1(s) using
                // t = Dot((P1 + D1*s) - P2,D2) / Dot(D2,D2) = (b*s + f) / e
                t = (b * s + f) / e;
                // If t in [0,1] done. Else clamp t, recompute s for the new value
                // of t using s = Dot((P2 + D2*t) - P1,D1) / Dot(D1,D1)= (t*b - c) / a
                // and clamp s to [0, 1]
                if (t < 0.0) {
                    t = 0.0f;
                    s = Math.min(Math.max(-c / a, 0.0f), 1.0f);
                } else if (t > 1.0) {
                    t = 1.0f;
                    s = Math.min(Math.max((b - c) / a, 0.0f), 1.0f);
                }
            }
        }
        resultA.set(a0X + d1x * s, a0Y + d1y * s, a0Z + d1z * s);
        resultB.set(b0X + d2x * t, b0Y + d2y * t, b0Z + d2z * t);
        float dX = resultAData[0] - resultBData[0], dY = resultAData[1] - resultBData[1], dZ = resultAData[2] - resultBData[2];
        return dX*dX + dY*dY + dZ*dZ;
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
    public static float findClosestPointsLineSegmentTriangle(
            float aX, float aY, float aZ, float bX, float bY, float bZ,
            float v0X, float v0Y, float v0Z, float v1X, float v1Y, float v1Z, float v2X, float v2Y, float v2Z,
            @Mutated Float3 lineSegmentResult, @Mutated Float3 triangleResult) {
        return findClosestPointsLineSegmentTriangle(aX, aY, aZ, bX, bY, bZ, v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, lineSegmentResult, triangleResult, 1E-6f);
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
     *         {@code |b - a| |v1 - v0| |v2 - v0|}. The default is {@code 1e-6}
     * @return the squared distance of the closest points
     */
    public static float findClosestPointsLineSegmentTriangle(
            float aX, float aY, float aZ, float bX, float bY, float bZ,
            float v0X, float v0Y, float v0Z, float v1X, float v1Y, float v1Z, float v2X, float v2Y, float v2Z,
            @Mutated Float3 lineSegmentResult, @Mutated Float3 triangleResult, float epsilon) {
                float[] lineSegmentResultData = ((Float3Impl) lineSegmentResult).data;
                float[] triangleResultData = ((Float3Impl) triangleResult).data;
        float min, d;
        float minlsX, minlsY, minlsZ, mintX, mintY, mintZ;
        // The segment may pass straight THROUGH the triangle, in which case the
        // distance is zero and both closest points are the crossing point. None
        // of the candidates below can see that: the three edge tests measure to
        // the boundary, and the two endpoint tests only fire when an endpoint
        // projects inside the face. With the segment crossing the interior and
        // both endpoints projecting outside, every candidate is strictly
        // positive and the smallest of them would be returned instead of 0.
        float dirX = bX - aX, dirY = bY - aY, dirZ = bZ - aZ;
        // The Moller-Trumbore determinant scales with |dir|*|v1-v0|*|v2-v0|, so the
        // parallel-ray epsilon must scale the same way: with a fixed 1E-6 a
        // millimetre-sized segment and triangle (determinant ~1e-9) always counted
        // as parallel and the crossing was never seen.
        float e1X = v1X - v0X, e1Y = v1Y - v0Y, e1Z = v1Z - v0Z;
        float e2X = v2X - v0X, e2Y = v2Y - v0Y, e2Z = v2Z - v0Z;
        float detScale = Math.sqrt(dirX * dirX + dirY * dirY + dirZ * dirZ)
                * Math.sqrt(e1X * e1X + e1Y * e1Y + e1Z * e1Z)
                * Math.sqrt(e2X * e2X + e2Y * e2Y + e2Z * e2Z);
        float tHit = intersectRayTriangle(aX, aY, aZ, dirX, dirY, dirZ,
                v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, epsilon * detScale);
        if (tHit >= 0.0f && tHit <= 1.0f) {
            float hX = aX + tHit * dirX, hY = aY + tHit * dirY, hZ = aZ + tHit * dirZ;
            lineSegmentResult.set(hX, hY, hZ);
            triangleResult.set(hX, hY, hZ);
            return 0.0f;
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
        float a = Float.NaN, b = Float.NaN, c = Float.NaN, nd = Float.NaN;
        if (testPointInTriangle(aX, aY, aZ, v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z)) {
            float v1Y0Y = v1Y - v0Y;
            float v2Z0Z = v2Z - v0Z;
            float v2Y0Y = v2Y - v0Y;
            float v1Z0Z = v1Z - v0Z;
            float v2X0X = v2X - v0X;
            float v1X0X = v1X - v0X;
            a = v1Y0Y * v2Z0Z - v2Y0Y * v1Z0Z;
            b = v1Z0Z * v2X0X - v2Z0Z * v1X0X;
            c = v1X0X * v2Y0Y - v2X0X * v1Y0Y;
            computed = true;
            float invLen = (1.0f / (float) Math.sqrt(a*a + b*b + c*c));
            a *= invLen; b *= invLen; c *= invLen;
            nd = -(a * v0X + b * v0Y + c * v0Z);
            d = (a * aX + b * aY + c * aZ + nd);
            float l = d;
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
                float v1Y0Y = v1Y - v0Y;
                float v2Z0Z = v2Z - v0Z;
                float v2Y0Y = v2Y - v0Y;
                float v1Z0Z = v1Z - v0Z;
                float v2X0X = v2X - v0X;
                float v1X0X = v1X - v0X;
                a = v1Y0Y * v2Z0Z - v2Y0Y * v1Z0Z;
                b = v1Z0Z * v2X0X - v2Z0Z * v1X0X;
                c = v1X0X * v2Y0Y - v2X0X * v1Y0Y;
                float invLen = (1.0f / (float) Math.sqrt(a*a + b*b + c*c));
                a *= invLen; b *= invLen; c *= invLen;
                nd = -(a * v0X + b * v0Y + c * v0Z);
            }
            d = (a * bX + b * bY + c * bZ + nd);
            float l = d;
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
            float v0X, float v0Y, float v0Z,
            float v1X, float v1Y, float v1Z,
            float v2X, float v2Y, float v2Z,
            float pX, float pY, float pZ,
            @Mutated Float3 result) {
        return IntersectionGenf.findClosestPointOnTriangle(v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, pX, pY, pZ, result);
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
    public static int findClosestPointOnTriangle(Float3R v0, Float3R v1, Float3R v2, Float3R p, @Mutated Float3 result) {
        float[] v0Data = ((Float3Impl) v0).data;
        float[] v1Data = ((Float3Impl) v1).data;
        float[] v2Data = ((Float3Impl) v2).data;
        float[] pData = ((Float3Impl) p).data;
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
    public static Float3 findClosestPointOnRectangle(
            float aX, float aY, float aZ,
            float bX, float bY, float bZ,
            float cX, float cY, float cZ,
            float pX, float pY, float pZ, @Mutated Float3 res) {
        return IntersectionGenf.findClosestPointOnRectangle(aX, aY, aZ, bX, bY, bZ, cX, cY, cZ, pX, pY, pZ, res);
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
            float centerX, float centerY, float centerZ, float radius, float velX, float velY, float velZ,
            float v0X, float v0Y, float v0Z, float v1X, float v1Y, float v1Z, float v2X, float v2Y, float v2Z,
            float epsilon, float maxT, @Mutated Float4 pointAndTime) {
        if (maxT <= 0.0f)
            return 0;
        float v10X = v1X - v0X;
        float v10Y = v1Y - v0Y;
        float v10Z = v1Z - v0Z;
        float v20X = v2X - v0X;
        float v20Y = v2Y - v0Y;
        float v20Z = v2Z - v0Z;
        // build triangle plane
        float a = v10Y * v20Z - v20Y * v10Z;
        float b = v10Z * v20X - v20Z * v10X;
        float c = v10X * v20Y - v20X * v10Y;
        float d = -(a * v0X + b * v0Y + c * v0Z);
        float invLen = (1.0f / (float) Math.sqrt(a * a + b * b + c * c));
        float signedDist = (a * centerX + b * centerY + c * centerZ + d) * invLen;
        // A sphere that already touches the triangle at t = 0 collides at t = 0, at the
        // triangle's closest point - whichever way it moves. The sweeps below assume a sphere
        // that starts clear of the triangle: for one that overlaps it they found no face
        // contact (the plane is entered before t = 0) and, for a vertex or an edge, the time
        // the contact ENDS (the lowest positive root of an already negative distance). Only a
        // sphere reaching the plane can touch the triangle, which keeps this off the common path.
        // (Written as !(> radius): a zero-area triangle has no plane, signedDist is NaN, and the
        // closest-point test below is then the only check that can see the overlap.)
        if (!(Math.abs(signedDist) > radius)) {
            Float3 closest = Joml.float3();
            int feature = findClosestPointOnTriangle(v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z,
                    centerX, centerY, centerZ, closest);
            float dx = ((Float3Impl) closest).data[0] - centerX, dy = ((Float3Impl) closest).data[1] - centerY, dz = ((Float3Impl) closest).data[2] - centerZ;
            if (dx * dx + dy * dy + dz * dz <= radius * radius) {
                pointAndTime.set(((Float3Impl) closest).data[0], ((Float3Impl) closest).data[1], ((Float3Impl) closest).data[2], 0.0f);
                return feature;
            }
        }
        float dot = (a * velX + b * velY + c * velZ) * invLen;
        if (dot < epsilon && dot > -epsilon)
            return 0;
        float pt0 = (radius - signedDist) / dot;
        float pt1 = (-radius - signedDist) / dot;
        // The sphere overlaps the triangle's plane exactly while t lies between
        // pt0 and pt1 (which is the earlier of the two depends on the sign of
        // `dot`), so no contact of any kind - face, edge or vertex - can occur
        // outside that window. A window entirely outside [0, maxT) means no
        // collision. The `tExit < 0` half also stops the face branch below from
        // reporting a collision that has already happened: without it, a sphere
        // receding from a triangle behind it returned POINT_ON_TRIANGLE_FACE at
        // a negative time.
        float tEnter = Math.min(pt0, pt1), tExit = Math.max(pt0, pt1);
        if (tEnter >= maxT || tExit < 0.0f)
            return 0;
        // The plane is reached first by the point of the sphere that faces it:
        // centre - radius*n when the centre is on the normal's side, centre +
        // radius*n when it is behind. That point meets the plane at tEnter, the
        // earlier of pt0/pt1, whichever side the sphere comes from - the old
        // `pt0` was that moment only for a sphere in front of the triangle; from
        // behind it named the exit of the trailing point, so a back-side
        // approach missed the face and fell through to a later edge contact.
        float lead = signedDist >= 0.0f ? -radius : radius;
        float p0X = centerX + lead * a * invLen + velX * tEnter;
        float p0Y = centerY + lead * b * invLen + velY * tEnter;
        float p0Z = centerZ + lead * c * invLen + velZ * tEnter;
        // tEnter is a candidate only while it is inside the requested time window
        // (a sphere overlapping the plane but not the triangle has tEnter < 0: it can only
        // reach the triangle through an edge or a vertex).
        boolean insideTriangle = tEnter >= 0.0f
                && testPointInTriangle(p0X, p0Y, p0Z, v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z);
        if (insideTriangle) {
            pointAndTime.set(p0X, p0Y, p0Z, tEnter);
            // testPointInTriangle includes the boundary. Classify it just
            // as for a sphere already touching the triangle at time zero.
            return findClosestPointOnTriangle(v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z,
                    p0X, p0Y, p0Z, Joml.float3());
        }
        int isect = 0;
        float t0 = maxT;
        float A = velX * velX + velY * velY + velZ * velZ;
        float radius2 = radius * radius;
        // test against v0
        float centerV0X = centerX - v0X;
        float centerV0Y = centerY - v0Y;
        float centerV0Z = centerZ - v0Z;
        float B0 = 2.0f * (velX * centerV0X + velY * centerV0Y + velZ * centerV0Z);
        float C0 = centerV0X * centerV0X + centerV0Y * centerV0Y + centerV0Z * centerV0Z - radius2;
        float root0 = computeLowestRoot(A, B0, C0, t0);
        if (root0 < t0) {
            pointAndTime.set(v0X, v0Y, v0Z, root0);
            t0 = root0;
            isect = POINT_ON_TRIANGLE_VERTEX_0;
        }
        // test against v1
        float centerV1X = centerX - v1X;
        float centerV1Y = centerY - v1Y;
        float centerV1Z = centerZ - v1Z;
        float centerV1Len = centerV1X * centerV1X + centerV1Y * centerV1Y + centerV1Z * centerV1Z;
        float B1 = 2.0f * (velX * centerV1X + velY * centerV1Y + velZ * centerV1Z);
        float C1 = centerV1Len - radius2;
        float root1 = computeLowestRoot(A, B1, C1, t0);
        if (root1 < t0) {
            pointAndTime.set(v1X, v1Y, v1Z, root1);
            t0 = root1;
            isect = POINT_ON_TRIANGLE_VERTEX_1;
        }
        // test against v2
        float centerV2X = centerX - v2X;
        float centerV2Y = centerY - v2Y;
        float centerV2Z = centerZ - v2Z;
        float B2 = 2.0f * (velX * centerV2X + velY * centerV2Y + velZ * centerV2Z);
        float C2 = centerV2X * centerV2X + centerV2Y * centerV2Y + centerV2Z * centerV2Z - radius2;
        float root2 = computeLowestRoot(A, B2, C2, t0);
        if (root2 < t0) {
            pointAndTime.set(v2X, v2Y, v2Z, root2);
            t0 = root2;
            isect = POINT_ON_TRIANGLE_VERTEX_2;
        }
        float velLen = velX * velX + velY * velY + velZ * velZ;
        // The edge sweeps. Each solves the quadratic of the sphere's centre reaching distance radius
        // from the edge's line, divided through by the edge's squared length: its coefficients are
        // then of degree 2 in the scene's scale like the vertex sweeps', not 4 - multiplied out they
        // gave computeLowestRoot a discriminant of degree 8, which overflowed in float from
        // coordinates of about 1e4 on (an edge contact came out as no collision) and underflowed
        // to roots that are not there at tiny scales. The division is the one f needed anyway.
        // test against edge10
        float len10 = v10X * v10X + v10Y * v10Y + v10Z * v10Z;
        float baseTo0Len = centerV0X * centerV0X + centerV0Y * centerV0Y + centerV0Z * centerV0Z;
        float v10Vel = (v10X * velX + v10Y * velY + v10Z * velZ);
        float inv10 = 1.0f / len10;
        float v10VelN = v10Vel * inv10;
        float A10 = v10Vel * v10VelN - velLen;
        float v10BaseTo0 = v10X * -centerV0X + v10Y * -centerV0Y + v10Z * -centerV0Z;
        float velBaseTo0 = velX * -centerV0X + velY * -centerV0Y + velZ * -centerV0Z;
        float v10BaseTo0N = v10BaseTo0 * inv10;
        float B10 = 2 * (velBaseTo0 - v10Vel * v10BaseTo0N);
        float C10 = (radius2 - baseTo0Len) + v10BaseTo0 * v10BaseTo0N;
        float root10 = computeLowestRoot(A10, B10, C10, t0);
        float f10 = v10VelN * root10 - v10BaseTo0N;
        if (f10 >= 0.0f && f10 <= 1.0f && root10 < t0) {
            pointAndTime.set(v0X + f10 * v10X, v0Y + f10 * v10Y, v0Z + f10 * v10Z, root10);
            t0 = root10;
            isect = POINT_ON_TRIANGLE_EDGE_01;
        }
        // test against edge20
        float len20 = v20X * v20X + v20Y * v20Y + v20Z * v20Z;
        float v20Vel = (v20X * velX + v20Y * velY + v20Z * velZ);
        float inv20 = 1.0f / len20;
        float v20VelN = v20Vel * inv20;
        float A20 = v20Vel * v20VelN - velLen;
        float v20BaseTo0 = v20X * -centerV0X + v20Y * -centerV0Y + v20Z * -centerV0Z;
        float v20BaseTo0N = v20BaseTo0 * inv20;
        float B20 = 2 * (velBaseTo0 - v20Vel * v20BaseTo0N);
        float C20 = (radius2 - baseTo0Len) + v20BaseTo0 * v20BaseTo0N;
        float root20 = computeLowestRoot(A20, B20, C20, t0);
        float f20 = v20VelN * root20 - v20BaseTo0N;
        if (f20 >= 0.0f && f20 <= 1.0f && root20 < t0) {
            pointAndTime.set(v0X + f20 * v20X, v0Y + f20 * v20Y, v0Z + f20 * v20Z, root20);
            t0 = root20;
            isect = POINT_ON_TRIANGLE_EDGE_20;
        }
        // test against edge21
        float v21X = v2X - v1X;
        float v21Y = v2Y - v1Y;
        float v21Z = v2Z - v1Z;
        float len21 = v21X * v21X + v21Y * v21Y + v21Z * v21Z;
        float baseTo1Len = centerV1Len;
        float v21Vel = (v21X * velX + v21Y * velY + v21Z * velZ);
        float inv21 = 1.0f / len21;
        float v21VelN = v21Vel * inv21;
        float A21 = v21Vel * v21VelN - velLen;
        float v21BaseTo1 = v21X * -centerV1X + v21Y * -centerV1Y + v21Z * -centerV1Z;
        float velBaseTo1 = velX * -centerV1X + velY * -centerV1Y + velZ * -centerV1Z;
        float v21BaseTo1N = v21BaseTo1 * inv21;
        float B21 = 2 * (velBaseTo1 - v21Vel * v21BaseTo1N);
        float C21 = (radius2 - baseTo1Len) + v21BaseTo1 * v21BaseTo1N;
        float root21 = computeLowestRoot(A21, B21, C21, t0);
        float f21 = v21VelN * root21 - v21BaseTo1N;
        if (f21 >= 0.0f && f21 <= 1.0f && root21 < t0) {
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
    public static float computeLowestRoot(float a, float b, float c, float maxR) {
        return IntersectionGenf.computeLowestRoot(a, b, c, maxR);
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
    public static boolean testPointInTriangle(float pX, float pY, float pZ, float v0X, float v0Y, float v0Z, float v1X, float v1Y, float v1Z, float v2X, float v2Y, float v2Z) {
        return IntersectionGenf.testPointInTriangle(pX, pY, pZ, v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z);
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
     *         {@code 2^-40}
     * @return <code>true</code> if the projection of the point lies inside the triangle
     */
    public static boolean testPointInTriangle(float pX, float pY, float pZ, float v0X, float v0Y, float v0Z, float v1X, float v1Y, float v1Z, float v2X, float v2Y, float v2Z, float epsilon) {
        return IntersectionGenf.testPointInTriangle(pX, pY, pZ, v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, epsilon);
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
    public static boolean intersectRaySphere(float originX, float originY, float originZ, float dirX, float dirY, float dirZ,
            float centerX, float centerY, float centerZ, float radiusSquared, @Mutated Float2 result) {
        return IntersectionGenf.intersectRaySphere(originX, originY, originZ, dirX, dirY, dirZ, centerX, centerY, centerZ, radiusSquared, result);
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
    public static boolean intersectRaySphere(Float3R origin, Float3R dir, Float3R center, float radiusSquared, @Mutated Float2 result) {
        float[] originData = ((Float3Impl) origin).data;
        float[] dirData = ((Float3Impl) dir).data;
        float[] centerData = ((Float3Impl) center).data;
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
    public static boolean intersectRaySphere(FloatRayR ray, FloatSphereR sphere, @Mutated Float2 result) {
        float[] rayData = ((FloatRayImpl) ray).data;
        float[] sphereData = ((FloatSphereImpl) sphere).data;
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
    public static boolean testRaySphere(float originX, float originY, float originZ, float dirX, float dirY, float dirZ,
            float centerX, float centerY, float centerZ, float radiusSquared) {
        return IntersectionGenf.testRaySphere(originX, originY, originZ, dirX, dirY, dirZ,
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
    public static boolean testRaySphere(Float3R origin, Float3R dir, Float3R center, float radiusSquared) {
        float[] originData = ((Float3Impl) origin).data;
        float[] dirData = ((Float3Impl) dir).data;
        float[] centerData = ((Float3Impl) center).data;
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
    public static boolean testRaySphere(FloatRayR ray, FloatSphereR sphere) {
        float[] rayData = ((FloatRayImpl) ray).data;
        float[] sphereData = ((FloatSphereImpl) sphere).data;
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
    public static boolean testLineSegmentSphere(float p0X, float p0Y, float p0Z, float p1X, float p1Y, float p1Z,
            float centerX, float centerY, float centerZ, float radiusSquared) {
        return IntersectionGenf.testLineSegmentSphere(p0X, p0Y, p0Z, p1X, p1Y, p1Z, centerX, centerY, centerZ, radiusSquared);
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
    public static boolean testLineSegmentSphere(Float3R p0, Float3R p1, Float3R center, float radiusSquared) {
        float[] p0Data = ((Float3Impl) p0).data;
        float[] p1Data = ((Float3Impl) p1).data;
        float[] centerData = ((Float3Impl) center).data;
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
     * @see #intersectRayAabb(Float3R, Float3R, Float3R, Float3R, Float2)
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
    public static boolean intersectRayAabb(float originX, float originY, float originZ, float dirX, float dirY, float dirZ,
            float minX, float minY, float minZ, float maxX, float maxY, float maxZ, @Mutated Float2 result) {
        return IntersectionGenf.intersectRayAabb(originX, originY, originZ, dirX, dirY, dirZ, minX, minY, minZ, maxX, maxY, maxZ, result);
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
     * @see #intersectRayAabb(float, float, float, float, float, float, float, float, float, float, float, float, Float2)
     * @param origin the ray's origin
     * @param dir the ray's direction
     * @param min the minimum corner of the axis-aligned box
     * @param max the maximum corner of the axis-aligned box
     * @param result receives the near and far parameters on a hit
     * @return <code>true</code> if the ray intersects the axis-aligned box
     */
    public static boolean intersectRayAabb(Float3R origin, Float3R dir, Float3R min, Float3R max, @Mutated Float2 result) {
        float[] originData = ((Float3Impl) origin).data;
        float[] dirData = ((Float3Impl) dir).data;
        float[] minData = ((Float3Impl) min).data;
        float[] maxData = ((Float3Impl) max).data;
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
     * @see #intersectRayAabb(float, float, float, float, float, float, float, float, float, float, float, float, Float2)
     * @param ray the ray
     * @param aabb the AABB
     * @param result receives the near and far parameters on a hit
     * @return <code>true</code> if the ray intersects the axis-aligned box
     */
    public static boolean intersectRayAabb(FloatRayR ray, FloatAABBR aabb, @Mutated Float2 result) {
        float[] rayData = ((FloatRayImpl) ray).data;
        float[] aabbData = ((FloatAABBImpl) aabb).data;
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
     * @see #intersectLineSegmentAabb(Float3R, Float3R, Float3R, Float3R, Float2)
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
    public static int intersectLineSegmentAabb(float p0X, float p0Y, float p0Z, float p1X, float p1Y, float p1Z,
            float minX, float minY, float minZ, float maxX, float maxY, float maxZ, @Mutated Float2 result) {
        return IntersectionGenf.intersectLineSegmentAabb(p0X, p0Y, p0Z, p1X, p1Y, p1Z,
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
     * @see #intersectLineSegmentAabb(Float3R, Float3R, Float3R, Float3R, Float2)
     * @param p0 the line segment's first endpoint
     * @param p1 the line segment's second endpoint
     * @param min the minimum corner of the axis-aligned box
     * @param max the maximum corner of the axis-aligned box
     * @param result receives the near and far parameters on a hit
     * @return {@link #INSIDE}, {@link #OUTSIDE}, {@link #ONE_INTERSECTION} or
     *         {@link #TWO_INTERSECTION}
     */
    public static int intersectLineSegmentAabb(Float3R p0, Float3R p1, Float3R min, Float3R max, @Mutated Float2 result) {
        float[] p0Data = ((Float3Impl) p0).data;
        float[] p1Data = ((Float3Impl) p1).data;
        float[] minData = ((Float3Impl) min).data;
        float[] maxData = ((Float3Impl) max).data;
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
     * @see #testRayAabb(Float3R, Float3R, Float3R, Float3R)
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
    public static boolean testRayAabb(float originX, float originY, float originZ, float dirX, float dirY, float dirZ,
            float minX, float minY, float minZ, float maxX, float maxY, float maxZ) {
        return IntersectionGenf.testRayAabb(originX, originY, originZ, dirX, dirY, dirZ, minX, minY, minZ, maxX, maxY, maxZ);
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
     * @see #testRayAabb(float, float, float, float, float, float, float, float, float, float, float, float)
     * @param origin the ray's origin
     * @param dir the ray's direction
     * @param min the minimum corner of the axis-aligned box
     * @param max the maximum corner of the axis-aligned box
     * @return <code>true</code> if the ray intersects the axis-aligned box
     */
    public static boolean testRayAabb(Float3R origin, Float3R dir, Float3R min, Float3R max) {
        float[] originData = ((Float3Impl) origin).data;
        float[] dirData = ((Float3Impl) dir).data;
        float[] minData = ((Float3Impl) min).data;
        float[] maxData = ((Float3Impl) max).data;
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
     * @see #testRayAabb(float, float, float, float, float, float, float, float, float, float, float, float)
     * @param ray the ray
     * @param aabb the AABB
     * @return <code>true</code> if the ray intersects the axis-aligned box
     */
    public static boolean testRayAabb(FloatRayR ray, FloatAABBR aabb) {
        float[] rayData = ((FloatRayImpl) ray).data;
        float[] aabbData = ((FloatAABBImpl) aabb).data;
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
     * @see #testRayTriangleFront(Float3R, Float3R, Float3R, Float3R, Float3R, float)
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
    public static boolean testRayTriangleFront(float originX, float originY, float originZ, float dirX, float dirY, float dirZ,
            float v0X, float v0Y, float v0Z, float v1X, float v1Y, float v1Z, float v2X, float v2Y, float v2Z,
            float epsilon) {
        return IntersectionGenf.testRayTriangleFront(originX, originY, originZ, dirX, dirY, dirZ, v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, epsilon);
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
     * @see #testRayTriangleFront(float, float, float, float, float, float, float, float, float, float, float, float, float, float, float, float)
     * @param origin the ray's origin
     * @param dir the ray's direction
     * @param v0 the position of the first vertex
     * @param v1 the position of the second vertex
     * @param v2 the position of the third vertex
     * @param epsilon the minimum value for both the determinant and the ray parameter
     *         {@code t}. The determinant scales with the direction length and the triangle area.
     * @return <code>true</code> if the ray intersects the front face of the triangle
     */
    public static boolean testRayTriangleFront(Float3R origin, Float3R dir, Float3R v0, Float3R v1, Float3R v2, float epsilon) {
        float[] originData = ((Float3Impl) origin).data;
        float[] dirData = ((Float3Impl) dir).data;
        float[] v0Data = ((Float3Impl) v0).data;
        float[] v1Data = ((Float3Impl) v1).data;
        float[] v2Data = ((Float3Impl) v2).data;
        return testRayTriangleFront(originData[0], originData[1], originData[2], dirData[0], dirData[1], dirData[2], v0Data[0], v0Data[1], v0Data[2], v1Data[0], v1Data[1], v1Data[2], v2Data[0], v2Data[1], v2Data[2], epsilon);
    }

    /**
     * Test whether the ray intersects either side of the triangle, regardless of vertex winding.
     * <p>
     * See <a href="http://www.graphics.cornell.edu/pubs/1997/MT97.pdf">Fast, Minimum Storage Ray/Triangle Intersection</a>.
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @see #testRayTriangle(Float3R, Float3R, Float3R, Float3R, Float3R, float)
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
    public static boolean testRayTriangle(float originX, float originY, float originZ, float dirX, float dirY, float dirZ,
            float v0X, float v0Y, float v0Z, float v1X, float v1Y, float v1Z, float v2X, float v2Y, float v2Z,
            float epsilon) {
        return IntersectionGenf.testRayTriangle(originX, originY, originZ, dirX, dirY, dirZ, v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, epsilon);
    }

    /**
     * Test whether the ray intersects either side of the triangle, regardless of vertex winding.
     * <p>
     * See <a href="http://www.graphics.cornell.edu/pubs/1997/MT97.pdf">Fast, Minimum Storage Ray/Triangle Intersection</a>.
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @see #testRayTriangle(float, float, float, float, float, float, float, float, float, float, float, float, float, float, float, float)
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
    public static boolean testRayTriangle(Float3R origin, Float3R dir, Float3R v0, Float3R v1, Float3R v2, float epsilon) {
        float[] originData = ((Float3Impl) origin).data;
        float[] dirData = ((Float3Impl) dir).data;
        float[] v0Data = ((Float3Impl) v0).data;
        float[] v1Data = ((Float3Impl) v1).data;
        float[] v2Data = ((Float3Impl) v2).data;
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
     * @see #testRayTriangleFront(Float3R, Float3R, Float3R, Float3R, Float3R, float)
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
    public static float intersectRayTriangleFront(float originX, float originY, float originZ, float dirX, float dirY, float dirZ,
            float v0X, float v0Y, float v0Z, float v1X, float v1Y, float v1Z, float v2X, float v2Y, float v2Z,
            float epsilon) {
        return IntersectionGenf.intersectRayTriangleFront(originX, originY, originZ, dirX, dirY, dirZ, v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, epsilon);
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
     * @see #intersectRayTriangleFront(float, float, float, float, float, float, float, float, float, float, float, float, float, float, float, float)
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
    public static float intersectRayTriangleFront(Float3R origin, Float3R dir, Float3R v0, Float3R v1, Float3R v2, float epsilon) {
        float[] originData = ((Float3Impl) origin).data;
        float[] dirData = ((Float3Impl) dir).data;
        float[] v0Data = ((Float3Impl) v0).data;
        float[] v1Data = ((Float3Impl) v1).data;
        float[] v2Data = ((Float3Impl) v2).data;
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
     * @see #testRayTriangle(Float3R, Float3R, Float3R, Float3R, Float3R, float)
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
    public static float intersectRayTriangle(float originX, float originY, float originZ, float dirX, float dirY, float dirZ,
            float v0X, float v0Y, float v0Z, float v1X, float v1Y, float v1Z, float v2X, float v2Y, float v2Z,
            float epsilon) {
        return IntersectionGenf.intersectRayTriangle(originX, originY, originZ, dirX, dirY, dirZ, v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, epsilon);
    }

    /**
     * Find where the ray intersects either side of the triangle, regardless of vertex winding.
     * <p>
     * See <a href="http://www.graphics.cornell.edu/pubs/1997/MT97.pdf">Fast, Minimum Storage Ray/Triangle Intersection</a>.
     * <p>
     * Valid input: {@code dir} must be non-zero; {@code epsilon} must not be negative.
     *
     * @see #intersectRayTriangle(float, float, float, float, float, float, float, float, float, float, float, float, float, float, float, float)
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
    public static float intersectRayTriangle(Float3R origin, Float3R dir, Float3R v0, Float3R v1, Float3R v2, float epsilon) {
        float[] originData = ((Float3Impl) origin).data;
        float[] dirData = ((Float3Impl) dir).data;
        float[] v0Data = ((Float3Impl) v0).data;
        float[] v1Data = ((Float3Impl) v1).data;
        float[] v2Data = ((Float3Impl) v2).data;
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
     * @see #testLineSegmentTriangle(Float3R, Float3R, Float3R, Float3R, Float3R, float)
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
    public static boolean testLineSegmentTriangle(float p0X, float p0Y, float p0Z, float p1X, float p1Y, float p1Z,
            float v0X, float v0Y, float v0Z, float v1X, float v1Y, float v1Z, float v2X, float v2Y, float v2Z,
            float epsilon) {
        return IntersectionGenf.testLineSegmentTriangle(p0X, p0Y, p0Z, p1X, p1Y, p1Z, v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, epsilon);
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
     * @see #testLineSegmentTriangle(float, float, float, float, float, float, float, float, float, float, float, float, float, float, float, float)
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
    public static boolean testLineSegmentTriangle(Float3R p0, Float3R p1, Float3R v0, Float3R v1, Float3R v2, float epsilon) {
        float[] p0Data = ((Float3Impl) p0).data;
        float[] p1Data = ((Float3Impl) p1).data;
        float[] v0Data = ((Float3Impl) v0).data;
        float[] v1Data = ((Float3Impl) v1).data;
        float[] v2Data = ((Float3Impl) v2).data;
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
     * @see #intersectLineSegmentTriangle(Float3R, Float3R, Float3R, Float3R, Float3R, float, Float3)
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
    public static boolean intersectLineSegmentTriangle(float p0X, float p0Y, float p0Z, float p1X, float p1Y, float p1Z,
            float v0X, float v0Y, float v0Z, float v1X, float v1Y, float v1Z, float v2X, float v2Y, float v2Z,
            float epsilon, @Mutated Float3 intersectionPoint) {
        return IntersectionGenf.intersectLineSegmentTriangle(p0X, p0Y, p0Z, p1X, p1Y, p1Z, v0X, v0Y, v0Z, v1X, v1Y, v1Z, v2X, v2Y, v2Z, epsilon, intersectionPoint);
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
     * @see #intersectLineSegmentTriangle(float, float, float, float, float, float, float, float, float, float, float, float, float, float, float, float, Float3)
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
    public static boolean intersectLineSegmentTriangle(Float3R p0, Float3R p1, Float3R v0, Float3R v1, Float3R v2, float epsilon, @Mutated Float3 intersectionPoint) {
        float[] p0Data = ((Float3Impl) p0).data;
        float[] p1Data = ((Float3Impl) p1).data;
        float[] v0Data = ((Float3Impl) v0).data;
        float[] v1Data = ((Float3Impl) v1).data;
        float[] v2Data = ((Float3Impl) v2).data;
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
    public static boolean intersectLineSegmentPlane(float p0X, float p0Y, float p0Z, float p1X, float p1Y, float p1Z,
            float a, float b, float c, float d, @Mutated Float3 intersectionPoint) {
        return IntersectionGenf.intersectLineSegmentPlane(p0X, p0Y, p0Z, p1X, p1Y, p1Z, a, b, c, d, intersectionPoint);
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
    public static boolean testLineCircle(float a, float b, float c, float centerX, float centerY, float radius) {
        return IntersectionGenf.testLineCircle(a, b, c, centerX, centerY, radius);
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
    public static boolean intersectLineCircle(float a, float b, float c, float centerX, float centerY, float radius, @Mutated Float3 intersectionCenterAndHL) {
        return IntersectionGenf.intersectLineCircle(a, b, c, centerX, centerY, radius, intersectionCenterAndHL);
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
    public static boolean intersectLineCircle(float x0, float y0, float x1, float y1, float centerX, float centerY, float radius, @Mutated Float3 intersectionCenterAndHL) {
        return IntersectionGenf.intersectLineCircle(x0, y0, x1, y1, centerX, centerY, radius, intersectionCenterAndHL);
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
    public static boolean testAarLine(float minX, float minY, float maxX, float maxY, float a, float b, float c) {
        return IntersectionGenf.testAarLine(minX, minY, maxX, maxY, a, b, c);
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
    public static boolean testAarLine(Float2R min, Float2R max, float a, float b, float c) {
        float[] minData = ((Float2Impl) min).data;
        float[] maxData = ((Float2Impl) max).data;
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
    public static boolean testAarLine(float minX, float minY, float maxX, float maxY, float x0, float y0, float x1, float y1) {
        return IntersectionGenf.testAarLine(minX, minY, maxX, maxY, x0, y0, x1, y1);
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
    public static boolean testAarAar(float minXA, float minYA, float maxXA, float maxYA, float minXB, float minYB, float maxXB, float maxYB) {
        return IntersectionGenf.testAarAar(minXA, minYA, maxXA, maxYA, minXB, minYB, maxXB, maxYB);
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
    public static boolean testAarAar(Float2R minA, Float2R maxA, Float2R minB, Float2R maxB) {
        float[] minAData = ((Float2Impl) minA).data;
        float[] maxAData = ((Float2Impl) maxA).data;
        float[] minBData = ((Float2Impl) minB).data;
        float[] maxBData = ((Float2Impl) maxB).data;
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
    public static boolean testMovingCircleCircle(float aX, float aY, float maX, float maY, float aR, float bX, float bY, float bR) {
        return IntersectionGenf.testMovingCircleCircle(aX, aY, maX, maY, aR, bX, bY, bR);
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
    public static boolean testMovingCircleCircle(Float2R centerA, Float2R moveA, float aR, Float2R centerB, float bR) {
        float[] centerAData = ((Float2Impl) centerA).data;
        float[] moveAData = ((Float2Impl) moveA).data;
        float[] centerBData = ((Float2Impl) centerB).data;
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
    public static boolean intersectCircleCircle(float aX, float aY, float radiusSquaredA, float bX, float bY, float radiusSquaredB, @Mutated Float3 intersectionCenterAndHL) {
        return IntersectionGenf.intersectCircleCircle(aX, aY, radiusSquaredA, bX, bY, radiusSquaredB, intersectionCenterAndHL);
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
    public static boolean intersectCircleCircle(Float2R centerA, float radiusSquaredA, Float2R centerB, float radiusSquaredB, @Mutated Float3 intersectionCenterAndHL) {
        float[] centerAData = ((Float2Impl) centerA).data;
        float[] centerBData = ((Float2Impl) centerB).data;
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
    public static boolean testCircleCircle(float aX, float aY, float rA, float bX, float bY, float rB) {
        return IntersectionGenf.testCircleCircle(aX, aY, rA, bX, bY, rB);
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
    public static boolean testCircleCircle(Float2R centerA, float radiusSquaredA, Float2R centerB, float radiusSquaredB) {
        float[] centerAData = ((Float2Impl) centerA).data;
        float[] centerBData = ((Float2Impl) centerB).data;
        // The scalar overload expects radii. Only the vector overload takes squared radii.
        return testCircleCircle(centerAData[0], centerAData[1], (float) Math.sqrt(radiusSquaredA), centerBData[0], centerBData[1], (float) Math.sqrt(radiusSquaredB));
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
    public static float distancePointLine(float pointX, float pointY, float a, float b, float c) {
        return IntersectionGenf.distancePointLine(pointX, pointY, a, b, c);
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
    public static float distancePointLine(float pointX, float pointY, float x0, float y0, float x1, float y1) {
        return IntersectionGenf.distancePointLine(pointX, pointY, x0, y0, x1, y1);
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
    public static float distancePointLine(float pX, float pY, float pZ,
            float x0, float y0, float z0, float x1, float y1, float z1) {
        return IntersectionGenf.distancePointLine(pX, pY, pZ, x0, y0, z0, x1, y1, z1);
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
    public static float intersectRayLine(float originX, float originY, float dirX, float dirY, float pointX, float pointY, float normalX, float normalY, float epsilon) {
        return IntersectionGenf.intersectRayLine(originX, originY, dirX, dirY, pointX, pointY, normalX, normalY, epsilon);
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
    public static float intersectRayLine(Float2R origin, Float2R dir, Float2R point, Float2R normal, float epsilon) {
        float[] originData = ((Float2Impl) origin).data;
        float[] dirData = ((Float2Impl) dir).data;
        float[] pointData = ((Float2Impl) point).data;
        float[] normalData = ((Float2Impl) normal).data;
        return intersectRayLine(originData[0], originData[1], dirData[0], dirData[1], pointData[0], pointData[1], normalData[0], normalData[1], epsilon);
    }

    /**
     * Find where the ray meets the segment, including both endpoints. Parallel rays, including
     * collinear ones, count as misses. A ray passing between the outer endpoints of two adjoining
     * segments hits at least one of them, even at their shared endpoint.
     * <p>
     * Valid input: {@code (dirX, dirY)} must be non-zero.
     *
     * @see #intersectRayLineSegment(Float2R, Float2R, Float2R, Float2R)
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
    public static float intersectRayLineSegment(float originX, float originY, float dirX, float dirY, float aX, float aY, float bX, float bY) {
        return IntersectionGenf.intersectRayLineSegment(originX, originY, dirX, dirY, aX, aY, bX, bY);
    }

    /**
     * Find where the ray meets the segment, including both endpoints. Parallel rays, including
     * collinear ones, count as misses. A ray passing between the outer endpoints of two adjoining
     * segments hits at least one of them, even at their shared endpoint.
     * <p>
     * Valid input: {@code dir} must be non-zero.
     *
     * @see #intersectRayLineSegment(float, float, float, float, float, float, float, float)
     * @param origin the ray's origin
     * @param dir the ray's direction
     * @param a the line segment's first endpoint
     * @param b the line segment's second endpoint
     * @return the intersection parameter {@code t} in {@code origin + t * dir}, or
     *         {@code -1.0} on a miss
     */
    public static float intersectRayLineSegment(Float2R origin, Float2R dir, Float2R a, Float2R b) {
        float[] originData = ((Float2Impl) origin).data;
        float[] dirData = ((Float2Impl) dir).data;
        float[] aData = ((Float2Impl) a).data;
        float[] bData = ((Float2Impl) b).data;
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
    public static boolean testAarCircle(float minX, float minY, float maxX, float maxY, float centerX, float centerY, float radiusSquared) {
        return IntersectionGenf.testAarCircle(minX, minY, maxX, maxY, centerX, centerY, radiusSquared);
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
    public static boolean testAarCircle(Float2R min, Float2R max, Float2R center, float radiusSquared) {
        float[] minData = ((Float2Impl) min).data;
        float[] maxData = ((Float2Impl) max).data;
        float[] centerData = ((Float2Impl) center).data;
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
    public static int findClosestPointOnTriangle(float v0X, float v0Y, float v1X, float v1Y, float v2X, float v2Y, float pX, float pY, @Mutated Float2 result) {
        return IntersectionGenf.findClosestPointOnTriangle(v0X, v0Y, v1X, v1Y, v2X, v2Y, pX, pY, result);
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
    public static int findClosestPointOnTriangle(Float2R v0, Float2R v1, Float2R v2, Float2R p, @Mutated Float2 result) {
        float[] v0Data = ((Float2Impl) v0).data;
        float[] v1Data = ((Float2Impl) v1).data;
        float[] v2Data = ((Float2Impl) v2).data;
        float[] pData = ((Float2Impl) p).data;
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
    public static boolean intersectRayCircle(float originX, float originY, float dirX, float dirY, 
            float centerX, float centerY, float radiusSquared, @Mutated Float2 result) {
        return IntersectionGenf.intersectRayCircle(originX, originY, dirX, dirY, centerX, centerY, radiusSquared, result);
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
    public static boolean intersectRayCircle(Float2R origin, Float2R dir, Float2R center, float radiusSquared, @Mutated Float2 result) {
        float[] originData = ((Float2Impl) origin).data;
        float[] dirData = ((Float2Impl) dir).data;
        float[] centerData = ((Float2Impl) center).data;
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
    public static boolean testRayCircle(float originX, float originY, float dirX, float dirY, 
            float centerX, float centerY, float radiusSquared) {
        return IntersectionGenf.testRayCircle(originX, originY, dirX, dirY, centerX, centerY, radiusSquared);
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
    public static boolean testRayCircle(Float2R origin, Float2R dir, Float2R center, float radiusSquared) {
        float[] originData = ((Float2Impl) origin).data;
        float[] dirData = ((Float2Impl) dir).data;
        float[] centerData = ((Float2Impl) center).data;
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
     * @see #intersectRayAar(Float2R, Float2R, Float2R, Float2R, Float2)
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
    public static int intersectRayAar(float originX, float originY, float dirX, float dirY, 
            float minX, float minY, float maxX, float maxY, @Mutated Float2 result) {
        float invDirX = 1.0f / dirX, invDirY = 1.0f / dirY;
        float tMinX = (minX - originX) * invDirX, tMaxX = (maxX - originX) * invDirX;
        float tMinY = (minY - originY) * invDirY, tMaxY = (maxY - originY) * invDirY;
        float nearX = invDirX >= 0.0f ? tMinX : tMaxX, farX = invDirX >= 0.0f ? tMaxX : tMinX;
        float nearY = invDirY >= 0.0f ? tMinY : tMaxY, farY = invDirY >= 0.0f ? tMaxY : tMinY;
        float tNear = nearY > nearX || Float.isNaN(nearX) ? nearY : nearX;
        float tFar = farY < farX || Float.isNaN(farX) ? farY : farX;
        // A single grazing contact is a miss, as in testRayAar.
        if (!(tNear < tFar && tFar >= 0.0f))
            return OUTSIDE;
        result.set(tNear, tFar);
        // Use the slab that supplied the entry (exit for an inside origin).
        // Reconstructing origin + t * dir can lose the hit coordinate for a
        // distant ray. Keep the corner tie order, including a ray along a
        // side, where that side's parameter is 0 * infinity.
        float tSide = tNear >= 0.0f ? tNear : tFar;
        if (tSide == tMinX || Float.isNaN(tMinX))
            return AAR_SIDE_MINX;
        if (tSide == tMinY || Float.isNaN(tMinY))
            return AAR_SIDE_MINY;
        if (tSide == tMaxX || Float.isNaN(tMaxX))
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
     * @see #intersectRayAar(float, float, float, float, float, float, float, float, Float2)
     * @param origin the ray's origin
     * @param dir the ray's direction
     * @param min the minimum corner of the axis-aligned rectangle
     * @param max the maximum corner of the axis-aligned rectangle
     * @param result receives the near and far parameters on a hit
     * @return the entry side, or {@code -1} on a miss. If the ray starts inside, return
     *         the exit side at {@code result.y}. The side is one of {@link #AAR_SIDE_MINX},
     *         {@link #AAR_SIDE_MINY}, {@link #AAR_SIDE_MAXX} or {@link #AAR_SIDE_MAXY}
     */
    public static int intersectRayAar(Float2R origin, Float2R dir, Float2R min, Float2R max, @Mutated Float2 result) {
        float[] originData = ((Float2Impl) origin).data;
        float[] dirData = ((Float2Impl) dir).data;
        float[] minData = ((Float2Impl) min).data;
        float[] maxData = ((Float2Impl) max).data;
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
     * @see #intersectLineSegmentAar(Float2R, Float2R, Float2R, Float2R, Float2)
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
    public static int intersectLineSegmentAar(float p0X, float p0Y, float p1X, float p1Y,
            float minX, float minY, float maxX, float maxY, @Mutated Float2 result) {
        return IntersectionGenf.intersectLineSegmentAar(p0X, p0Y, p1X, p1Y, minX, minY, maxX, maxY, result);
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
     * @see #intersectLineSegmentAar(float, float, float, float, float, float, float, float, Float2)
     * @param p0 the line segment's first endpoint
     * @param p1 the line segment's second endpoint
     * @param min the minimum corner of the axis-aligned rectangle
     * @param max the maximum corner of the axis-aligned rectangle
     * @param result receives the near and far parameters on a hit
     * @return {@link #INSIDE}, {@link #OUTSIDE}, {@link #ONE_INTERSECTION} or
     *         {@link #TWO_INTERSECTION}
     */
    public static int intersectLineSegmentAar(Float2R p0, Float2R p1, Float2R min, Float2R max, @Mutated Float2 result) {
        float[] p0Data = ((Float2Impl) p0).data;
        float[] p1Data = ((Float2Impl) p1).data;
        float[] minData = ((Float2Impl) min).data;
        float[] maxData = ((Float2Impl) max).data;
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
     * @see #testRayAar(Float2R, Float2R, Float2R, Float2R)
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
    public static boolean testRayAar(float originX, float originY, float dirX, float dirY, float minX, float minY, float maxX, float maxY) {
        return IntersectionGenf.testRayAar(originX, originY, dirX, dirY, minX, minY, maxX, maxY);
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
     * @see #testRayAar(float, float, float, float, float, float, float, float)
     * @param origin the ray's origin
     * @param dir the ray's direction
     * @param min the minimum corner of the axis-aligned rectangle
     * @param max the maximum corner of the axis-aligned rectangle
     * @return <code>true</code> if the ray intersects the axis-aligned rectangle
     */
    public static boolean testRayAar(Float2R origin, Float2R dir, Float2R min, Float2R max) {
        float[] originData = ((Float2Impl) origin).data;
        float[] dirData = ((Float2Impl) dir).data;
        float[] minData = ((Float2Impl) min).data;
        float[] maxData = ((Float2Impl) max).data;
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
    public static boolean testPointTriangle(float pX, float pY, float v0X, float v0Y, float v1X, float v1Y, float v2X, float v2Y) {
        return IntersectionGenf.testPointTriangle(pX, pY, v0X, v0Y, v1X, v1Y, v2X, v2Y);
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
    public static boolean testPointTriangle(Float2R point, Float2R v0, Float2R v1, Float2R v2) {
        float[] pointData = ((Float2Impl) point).data;
        float[] v0Data = ((Float2Impl) v0).data;
        float[] v1Data = ((Float2Impl) v1).data;
        float[] v2Data = ((Float2Impl) v2).data;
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
    public static boolean testPointAar(float pX, float pY, float minX, float minY, float maxX, float maxY) {
        return IntersectionGenf.testPointAar(pX, pY, minX, minY, maxX, maxY);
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
    public static boolean testPointCircle(float pX, float pY, float centerX, float centerY, float radiusSquared) {
        return IntersectionGenf.testPointCircle(pX, pY, centerX, centerY, radiusSquared);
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
    public static boolean testCircleTriangle(float centerX, float centerY, float radiusSquared, float v0X, float v0Y, float v1X, float v1Y, float v2X, float v2Y) {
        return IntersectionGenf.testCircleTriangle(centerX, centerY, radiusSquared, v0X, v0Y, v1X, v1Y, v2X, v2Y);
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
    public static boolean testCircleTriangle(Float2R center, float radiusSquared, Float2R v0, Float2R v1, Float2R v2) {
        float[] centerData = ((Float2Impl) center).data;
        float[] v0Data = ((Float2Impl) v0).data;
        float[] v1Data = ((Float2Impl) v1).data;
        float[] v2Data = ((Float2Impl) v2).data;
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
    public static int intersectPolygonRay(float[] verticesXY, float originX, float originY, float dirX, float dirY, @Mutated Float2 p) {
        int count = verticesXY.length >> 1;
        if (count == 0) return -1; // no vertices, no edge to hit
        // The vertices are taken from the origin, and the sign of dir x vertex tells on which side of the ray's line
        // each of them lies. The line meets an edge whose ends are not on the same side (an edge along the ray has both
        // on the line and does not count). Two edges have the same side for their common vertex, so no ray gets through
        // between them, as it did where the parameter along the edge, a rounded quotient, decided.
        double aX = (double) verticesXY[(count - 1) << 1] - originX, aY = (double) verticesXY[((count - 1) << 1) + 1] - originY;
        double aSide = dirX * aY - dirY * aX, nearestT = Double.POSITIVE_INFINITY;
        int edgeIndex = -1;
        for (int i = 0; i < count; i++) {
            double bX = (double) verticesXY[i << 1] - originX, bY = (double) verticesXY[(i << 1) + 1] - originY;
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
        if (edgeIndex != -1) p.set((float) (originX + nearestT * dirX), (float) (originY + nearestT * dirY));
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
    public static int intersectPolygonRay(Float2R[] vertices, float originX, float originY, float dirX, float dirY, @Mutated Float2 p) {
        int count = vertices.length;
        if (count == 0) return -1; // no vertices, no edge to hit
        // The vertices are taken from the origin, and the sign of dir x vertex tells on which side of the ray's line
        // each of them lies. The line meets an edge whose ends are not on the same side (an edge along the ray has both
        // on the line and does not count). Two edges have the same side for their common vertex, so no ray gets through
        // between them, as it did where the parameter along the edge, a rounded quotient, decided.
        double aX = (double) ((Float2Impl) vertices[count - 1]).data[0] - originX, aY = (double) ((Float2Impl) vertices[count - 1]).data[1] - originY;
        double aSide = dirX * aY - dirY * aX, nearestT = Double.POSITIVE_INFINITY;
        int edgeIndex = -1;
        for (int i = 0; i < count; i++) {
            double bX = (double) ((Float2Impl) vertices[i]).data[0] - originX, bY = (double) ((Float2Impl) vertices[i]).data[1] - originY;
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
        if (edgeIndex != -1) p.set((float) (originX + nearestT * dirX), (float) (originY + nearestT * dirY));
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
    public static boolean intersectLineLine(float ps1x, float ps1y, float pe1x, float pe1y, float ps2x, float ps2y, float pe2x, float pe2y, @Mutated Float2 p) {
        return IntersectionGenf.intersectLineLine(ps1x, ps1y, pe1x, pe1y, ps2x, ps2y, pe2x, pe2y, p);
    }

    private static boolean separatingAxis(Float2R[] v1s, Float2R[] v2s, float aX, float aY) {
        float minA = Float.POSITIVE_INFINITY, maxA = Float.NEGATIVE_INFINITY;
        float minB = Float.POSITIVE_INFINITY, maxB = Float.NEGATIVE_INFINITY;
        int maxLen = Math.max(v1s.length, v2s.length);
        /* Project both polygons on axis */
        for (int k = 0; k < maxLen; k++) {
            if (k < v1s.length) {
                Float2R v1 = v1s[k];
                float d = ((Float2Impl) v1).data[0] * aX + ((Float2Impl) v1).data[1] * aY;
                if (d < minA) minA = d;
                if (d > maxA) maxA = d;
            }
            if (k < v2s.length) {
                Float2R v2 = v2s[k];
                float d = ((Float2Impl) v2).data[0] * aX + ((Float2Impl) v2).data[1] * aY;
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
    public static boolean testPolygonPolygon(Float2R[] v1s, Float2R[] v2s) {
        /* A polygon without vertices intersects nothing */
        if (v1s.length == 0 || v2s.length == 0)
            return false;
        /* Try to find a separating axis using the first polygon's edges */
        for (int i = 0, j = v1s.length - 1; i < v1s.length; j = i, i++) {
            Float2R s = v1s[i], t = v1s[j];
            if (separatingAxis(v1s, v2s, ((Float2Impl) s).data[1] - ((Float2Impl) t).data[1], ((Float2Impl) t).data[0] - ((Float2Impl) s).data[0]))
                return false;
        }
        /* Try to find a separating axis using the second polygon's edges */
        for (int i = 0, j = v2s.length - 1; i < v2s.length; j = i, i++) {
            Float2R s = v2s[i], t = v2s[j];
            if (separatingAxis(v1s, v2s, ((Float2Impl) s).data[1] - ((Float2Impl) t).data[1], ((Float2Impl) t).data[0] - ((Float2Impl) s).data[0]))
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
                Float2R s = v1s[i], t = v1s[j];
                if (separatingAxis(v1s, v2s, ((Float2Impl) t).data[0] - ((Float2Impl) s).data[0], ((Float2Impl) t).data[1] - ((Float2Impl) s).data[1]))
                    return false;
            }
        if (flat2)
            for (int i = 0, j = v2s.length - 1; i < v2s.length; j = i, i++) {
                Float2R s = v2s[i], t = v2s[j];
                if (separatingAxis(v1s, v2s, ((Float2Impl) t).data[0] - ((Float2Impl) s).data[0], ((Float2Impl) t).data[1] - ((Float2Impl) s).data[1]))
                    return false;
            }
        if (flat1 && flat2) {
            Float2R p = v1s[0], q = v2s[0];
            if (separatingAxis(v1s, v2s, ((Float2Impl) q).data[0] - ((Float2Impl) p).data[0], ((Float2Impl) q).data[1] - ((Float2Impl) p).data[1]))
                return false;
        }
        return true;
    }

    /**
     * A polygon with zero signed area reduces to a point, a segment or collinear vertices.
     */
    private static boolean isFlat(Float2R[] vs) {
        float area2 = 0;
        for (int i = 0, j = vs.length - 1; i < vs.length; j = i, i++)
            area2 += ((Float2Impl) vs[j]).data[0] * ((Float2Impl) vs[i]).data[1] - ((Float2Impl) vs[i]).data[0] * ((Float2Impl) vs[j]).data[1];
        return area2 == 0;
    }

    // ──────────────────────────────────────────────────────────────────────
    //  3-D point-in-volume and AABB containment tests.
    //
    //  Not part of JOML 1's Intersectionf surface (which has only 2-D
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
    public static boolean testPointAabb(float pX, float pY, float pZ,
            float minX, float minY, float minZ,
            float maxX, float maxY, float maxZ) {
        return IntersectionGenf.testPointAabb(pX, pY, pZ, minX, minY, minZ, maxX, maxY, maxZ);
    }

    /**
     * Test whether the point is inside the axis-aligned box or on its boundary.
     * <p>
     * Valid input: {@code min} must not exceed {@code max} in any component.
     */
    public static boolean testPointAabb(Float3R point, Float3R min, Float3R max) {
        float[] pointData = ((Float3Impl) point).data;
        float[] minData = ((Float3Impl) min).data;
        float[] maxData = ((Float3Impl) max).data;
        return testPointAabb(pointData[0], pointData[1], pointData[2],
                minData[0], minData[1], minData[2], maxData[0], maxData[1], maxData[2]);
    }

    /**
     * Test whether the point is inside the axis-aligned box or on its boundary.
     * <p>
     * Valid input: the minimum corner of {@code aabb} must not exceed the maximum corner of
     * {@code aabb} in any component.
     */
    public static boolean testPointAabb(Float3R point, FloatAABBR aabb) {
        float[] pointData = ((Float3Impl) point).data;
        float[] aabbData = ((FloatAABBImpl) aabb).data;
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
    public static boolean testPointSphere(float pX, float pY, float pZ,
            float centerX, float centerY, float centerZ, float radiusSquared) {
        return IntersectionGenf.testPointSphere(pX, pY, pZ, centerX, centerY, centerZ, radiusSquared);
    }

    /**
     * Test whether the point is inside the sphere or on its surface. Pass the squared radius.
     * <p>
     * Valid input: {@code radiusSquared} must not be negative.
     */
    public static boolean testPointSphere(Float3R point, Float3R center, float radiusSquared) {
        float[] pointData = ((Float3Impl) point).data;
        float[] centerData = ((Float3Impl) center).data;
        return testPointSphere(pointData[0], pointData[1], pointData[2],
                centerData[0], centerData[1], centerData[2], radiusSquared);
    }

    /**
     * Test whether the point is inside the sphere or on its surface.
     * <p>
     * Valid input: the radius of {@code sphere} must not be negative.
     */
    public static boolean testPointSphere(Float3R point, FloatSphereR sphere) {
        float[] pointData = ((Float3Impl) point).data;
        float[] sphereData = ((FloatSphereImpl) sphere).data;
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
     * @see #testAabbAabbContains(Float3R, Float3R, Float3R, Float3R)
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
            float oMinX, float oMinY, float oMinZ, float oMaxX, float oMaxY, float oMaxZ,
            float iMinX, float iMinY, float iMinZ, float iMaxX, float iMaxY, float iMaxZ) {
        return IntersectionGenf.testAabbAabbContains(oMinX, oMinY, oMinZ, oMaxX, oMaxY, oMaxZ,
                iMinX, iMinY, iMinZ, iMaxX, iMaxY, iMaxZ);
    }

    /**
     * Test whether the outer box contains the entire inner box. The boxes may touch along the
     * boundary.
     * <p>
     * Valid input: {@code oMin} must not exceed {@code oMax} in any component; {@code iMin} must
     * not exceed {@code iMax} in any component.
     */
    public static boolean testAabbAabbContains(Float3R oMin, Float3R oMax, Float3R iMin, Float3R iMax) {
        float[] oMinData = ((Float3Impl) oMin).data;
        float[] oMaxData = ((Float3Impl) oMax).data;
        float[] iMinData = ((Float3Impl) iMin).data;
        float[] iMaxData = ((Float3Impl) iMax).data;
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
    public static boolean testAabbAabbContains(FloatAABBR outer, FloatAABBR inner) {
        float[] outerData = ((FloatAABBImpl) outer).data;
        float[] innerData = ((FloatAABBImpl) inner).data;
        return testAabbAabbContains(
                outerData[0], outerData[1], outerData[2], outerData[3], outerData[4], outerData[5],
                innerData[0], innerData[1], innerData[2], innerData[3], innerData[4], innerData[5]);
    }

}
