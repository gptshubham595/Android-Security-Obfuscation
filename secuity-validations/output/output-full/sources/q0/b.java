package q0;

import android.graphics.Outline;
import android.graphics.RectF;
import android.os.Build;
import f0.a0;
import java.util.Locale;
import n0.q;
import n0.r;
import n0.s;
import n0.t;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final d f2543a;

    /* renamed from: f, reason: collision with root package name */
    public Outline f2548f;

    /* renamed from: j, reason: collision with root package name */
    public float f2552j;

    /* renamed from: k, reason: collision with root package name */
    public t f2553k;

    /* renamed from: l, reason: collision with root package name */
    public n0.g f2554l;

    /* renamed from: m, reason: collision with root package name */
    public n0.g f2555m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f2556n;

    /* renamed from: o, reason: collision with root package name */
    public p0.b f2557o;

    /* renamed from: p, reason: collision with root package name */
    public a0 f2558p;

    /* renamed from: q, reason: collision with root package name */
    public int f2559q;

    /* renamed from: s, reason: collision with root package name */
    public boolean f2561s;

    /* renamed from: t, reason: collision with root package name */
    public long f2562t;

    /* renamed from: u, reason: collision with root package name */
    public long f2563u;

    /* renamed from: v, reason: collision with root package name */
    public long f2564v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f2565w;

    /* renamed from: x, reason: collision with root package name */
    public RectF f2566x;

    /* renamed from: b, reason: collision with root package name */
    public w1.c f2544b = p0.c.f2500a;

    /* renamed from: c, reason: collision with root package name */
    public w1.i f2545c = w1.i.f3639d;

    /* renamed from: d, reason: collision with root package name */
    public p3.h f2546d = a.f2540f;

    /* renamed from: e, reason: collision with root package name */
    public final b1.a f2547e = new b1.a(15, this);

    /* renamed from: g, reason: collision with root package name */
    public boolean f2549g = true;

    /* renamed from: h, reason: collision with root package name */
    public long f2550h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f2551i = 9205357640488583168L;

    /* renamed from: r, reason: collision with root package name */
    public final n0.e f2560r = new n0.e();

    static {
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        p3.g.d(lowerCase, "toLowerCase(...)");
        lowerCase.equals("robolectric");
    }

    public b(d dVar) {
        this.f2543a = dVar;
        dVar.K(false);
        this.f2562t = 0L;
        this.f2563u = 0L;
        this.f2564v = 9205357640488583168L;
    }

    public final void a() {
        Outline outline;
        if (this.f2549g) {
            boolean z4 = this.f2565w;
            Outline outline2 = null;
            d dVar = this.f2543a;
            if (z4 || dVar.v() > 0.0f) {
                n0.g gVar = this.f2554l;
                if (gVar != null) {
                    RectF rectF = this.f2566x;
                    if (rectF == null) {
                        rectF = new RectF();
                        this.f2566x = rectF;
                    }
                    boolean z5 = gVar instanceof n0.g;
                    if (!z5) {
                        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                    }
                    gVar.f2262a.computeBounds(rectF, false);
                    int i4 = Build.VERSION.SDK_INT;
                    if (i4 > 28 || gVar.f2262a.isConvex()) {
                        outline = this.f2548f;
                        if (outline == null) {
                            outline = new Outline();
                            this.f2548f = outline;
                        }
                        if (i4 >= 30) {
                            if (!z5) {
                                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                            }
                            outline.setPath(gVar.f2262a);
                        } else {
                            if (!z5) {
                                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                            }
                            outline.setConvexPath(gVar.f2262a);
                        }
                        this.f2556n = !outline.canClip();
                    } else {
                        Outline outline3 = this.f2548f;
                        if (outline3 != null) {
                            outline3.setEmpty();
                        }
                        this.f2556n = true;
                        outline = null;
                    }
                    this.f2554l = gVar;
                    if (outline != null) {
                        outline.setAlpha(dVar.a());
                        outline2 = outline;
                    }
                    dVar.x(outline2, (4294967295L & Math.round(rectF.height())) | (Math.round(rectF.width()) << 32));
                    if (this.f2556n && this.f2565w) {
                        dVar.K(false);
                        dVar.H();
                    } else {
                        dVar.K(this.f2565w);
                    }
                } else {
                    dVar.K(this.f2565w);
                    Outline outline4 = this.f2548f;
                    if (outline4 == null) {
                        outline4 = new Outline();
                        this.f2548f = outline4;
                    }
                    Outline outline5 = outline4;
                    long jZ = o1.b.z(this.f2563u);
                    long j4 = this.f2550h;
                    long j5 = this.f2551i;
                    if (j5 != 9205357640488583168L) {
                        jZ = j5;
                    }
                    int i5 = (int) (j4 >> 32);
                    int i6 = (int) (j4 & 4294967295L);
                    int i7 = (int) (jZ >> 32);
                    outline5.setRoundRect(Math.round(Float.intBitsToFloat(i5)), Math.round(Float.intBitsToFloat(i6)), Math.round(Float.intBitsToFloat(i7) + Float.intBitsToFloat(i5)), Math.round(Float.intBitsToFloat((int) (jZ & 4294967295L)) + Float.intBitsToFloat(i6)), this.f2552j);
                    outline5.setAlpha(dVar.a());
                    dVar.x(outline5, (4294967295L & Math.round(Float.intBitsToFloat(r15))) | (Math.round(Float.intBitsToFloat(i7)) << 32));
                }
            } else {
                dVar.K(false);
                dVar.x(null, 0L);
            }
        }
        this.f2549g = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b() {
        /*
            r15 = this;
            boolean r0 = r15.f2561s
            if (r0 == 0) goto L75
            int r0 = r15.f2559q
            if (r0 != 0) goto L75
            n0.e r0 = r15.f2560r
            java.lang.Object r1 = r0.f2256b
            q0.b r1 = (q0.b) r1
            if (r1 == 0) goto L1c
            int r2 = r1.f2559q
            int r2 = r2 + (-1)
            r1.f2559q = r2
            r1.b()
            r1 = 0
            r0.f2256b = r1
        L1c:
            java.lang.Object r0 = r0.f2258d
            i.g0 r0 = (i.g0) r0
            if (r0 == 0) goto L70
            java.lang.Object[] r1 = r0.f1509b
            long[] r2 = r0.f1508a
            int r3 = r2.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L6d
            r4 = 0
            r5 = r4
        L2d:
            r6 = r2[r5]
            long r8 = ~r6
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L68
            int r8 = r5 - r3
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r4
        L47:
            if (r10 >= r8) goto L66
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L62
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r1[r11]
            q0.b r11 = (q0.b) r11
            int r12 = r11.f2559q
            int r12 = r12 + (-1)
            r11.f2559q = r12
            r11.b()
        L62:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L47
        L66:
            if (r8 != r9) goto L6d
        L68:
            if (r5 == r3) goto L6d
            int r5 = r5 + 1
            goto L2d
        L6d:
            r0.b()
        L70:
            q0.d r0 = r15.f2543a
            r0.H()
        L75:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: q0.b.b():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0094  */
    /* JADX WARN: Type inference failed for: r1v5, types: [o3.c, p3.h] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(p0.d r15) {
        /*
            r14 = this;
            n0.e r0 = r14.f2560r
            java.lang.Object r1 = r0.f2256b
            q0.b r1 = (q0.b) r1
            r0.f2257c = r1
            java.lang.Object r1 = r0.f2258d
            i.g0 r1 = (i.g0) r1
            if (r1 == 0) goto L29
            boolean r2 = r1.h()
            if (r2 == 0) goto L29
            java.lang.Object r2 = r0.f2259e
            i.g0 r2 = (i.g0) r2
            if (r2 != 0) goto L23
            int r2 = i.n0.f1554a
            i.g0 r2 = new i.g0
            r2.<init>()
            r0.f2259e = r2
        L23:
            r2.i(r1)
            r1.b()
        L29:
            r1 = 1
            r0.f2255a = r1
            p3.h r1 = r14.f2546d
            r1.h(r15)
            r15 = 0
            r0.f2255a = r15
            java.lang.Object r1 = r0.f2257c
            q0.b r1 = (q0.b) r1
            if (r1 == 0) goto L43
            int r2 = r1.f2559q
            int r2 = r2 + (-1)
            r1.f2559q = r2
            r1.b()
        L43:
            java.lang.Object r0 = r0.f2259e
            i.g0 r0 = (i.g0) r0
            if (r0 == 0) goto L9c
            boolean r1 = r0.h()
            if (r1 == 0) goto L9c
            java.lang.Object[] r1 = r0.f1509b
            long[] r2 = r0.f1508a
            int r3 = r2.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L99
            r4 = r15
        L59:
            r5 = r2[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L94
            int r7 = r4 - r3
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r15
        L73:
            if (r9 >= r7) goto L92
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L8e
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            q0.b r10 = (q0.b) r10
            int r11 = r10.f2559q
            int r11 = r11 + (-1)
            r10.f2559q = r11
            r10.b()
        L8e:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L73
        L92:
            if (r7 != r8) goto L99
        L94:
            if (r4 == r3) goto L99
            int r4 = r4 + 1
            goto L59
        L99:
            r0.b()
        L9c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: q0.b.c(p0.d):void");
    }

    public final t d() {
        t rVar;
        t tVar = this.f2553k;
        n0.g gVar = this.f2554l;
        if (tVar != null) {
            return tVar;
        }
        if (gVar != null) {
            q qVar = new q(gVar);
            this.f2553k = qVar;
            return qVar;
        }
        long jZ = o1.b.z(this.f2563u);
        long j4 = this.f2550h;
        long j5 = this.f2551i;
        if (j5 != 9205357640488583168L) {
            jZ = j5;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j4 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j4 & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jZ >> 32)) + fIntBitsToFloat;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jZ & 4294967295L)) + fIntBitsToFloat2;
        if (this.f2552j > 0.0f) {
            rVar = new s(r3.a.c(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4, (Float.floatToRawIntBits(r0) << 32) | (4294967295L & Float.floatToRawIntBits(r0))));
        } else {
            rVar = new r(new m0.c(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4));
        }
        this.f2553k = rVar;
        return rVar;
    }

    public final void e(long j4, long j5, float f4) {
        if (m0.b.a(this.f2550h, j4) && this.f2551i == j5 && this.f2552j == f4 && this.f2554l == null) {
            return;
        }
        this.f2553k = null;
        this.f2554l = null;
        this.f2549g = true;
        this.f2556n = false;
        this.f2550h = j4;
        this.f2551i = j5;
        this.f2552j = f4;
        a();
    }
}
