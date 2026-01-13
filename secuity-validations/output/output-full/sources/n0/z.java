package n0;

import b1.r0;
import b1.z1;
import c1.p0;
import z0.d0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class z extends h0.l implements b1.x, z1 {
    public long A;
    public int B;
    public b1.a C;

    /* renamed from: r, reason: collision with root package name */
    public float f2303r;

    /* renamed from: s, reason: collision with root package name */
    public float f2304s;

    /* renamed from: t, reason: collision with root package name */
    public float f2305t;

    /* renamed from: u, reason: collision with root package name */
    public float f2306u;

    /* renamed from: v, reason: collision with root package name */
    public float f2307v;

    /* renamed from: w, reason: collision with root package name */
    public long f2308w;

    /* renamed from: x, reason: collision with root package name */
    public y f2309x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f2310y;

    /* renamed from: z, reason: collision with root package name */
    public long f2311z;

    @Override // h0.l
    public final boolean O() {
        return false;
    }

    @Override // b1.z1
    public final boolean a() {
        return false;
    }

    @Override // b1.x
    public final z0.a0 n(r0 r0Var, z0.y yVar, long j4) {
        d0 d0VarC = yVar.c(j4);
        return r0Var.f(d0VarC.f3853d, d0VarC.f3854e, e3.v.f1131d, new p0(7, d0VarC, this));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SimpleGraphicsLayerModifier(scaleX=");
        sb.append(this.f2303r);
        sb.append(", scaleY=");
        sb.append(this.f2304s);
        sb.append(", alpha = ");
        sb.append(this.f2305t);
        sb.append(", translationX=0.0, translationY=0.0, shadowElevation=");
        sb.append(this.f2306u);
        sb.append(", rotationX=0.0, rotationY=0.0, rotationZ=0.0, cameraDistance=");
        sb.append(this.f2307v);
        sb.append(", transformOrigin=");
        long j4 = this.f2308w;
        int i4 = a0.f2251b;
        sb.append((Object) ("TransformOrigin(packedValue=" + j4 + ')'));
        sb.append(", shape=");
        sb.append(this.f2309x);
        sb.append(", clip=");
        sb.append(this.f2310y);
        sb.append(", renderEffect=null, ambientShadowColor=");
        b1.c.g(this.f2311z, sb, ", spotShadowColor=");
        b1.c.g(this.A, sb, ", compositingStrategy=CompositingStrategy(value=0), blendMode=");
        sb.append((Object) v.q(this.B));
        sb.append(", colorFilter=null)");
        return sb.toString();
    }

    @Override // b1.z1
    public final void x(i1.i iVar) {
    }
}
