package z1;

import i.d1;
import i3.x;
import y1.l;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f6250a;

    /* renamed from: b, reason: collision with root package name */
    private static final float[] f6251b;

    /* renamed from: c, reason: collision with root package name */
    private static volatile d1 f6252c;

    /* renamed from: d, reason: collision with root package name */
    private static final Object[] f6253d;

    /* renamed from: e, reason: collision with root package name */
    public static final int f6254e;

    static {
        b bVar = new b();
        f6250a = bVar;
        f6251b = new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};
        f6252c = new d1(0, 1, null);
        Object[] objArr = new Object[0];
        f6253d = objArr;
        synchronized (objArr) {
            bVar.h(f6252c, 1.15f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            bVar.h(f6252c, 1.3f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            bVar.h(f6252c, 1.5f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            bVar.h(f6252c, 1.8f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            bVar.h(f6252c, 2.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
            x xVar = x.f2830a;
        }
        if (!(bVar.e(f6252c.e(0)) - 0.01f > 1.03f)) {
            l.b("You should only apply non-linear scaling to font scales > 1");
        }
        f6254e = 8;
    }

    private b() {
    }

    private final a a(a aVar, a aVar2, float f5) {
        float[] fArr = f6251b;
        float[] fArr2 = new float[fArr.length];
        int length = fArr.length;
        for (int i5 = 0; i5 < length; i5++) {
            float f6 = f6251b[i5];
            fArr2[i5] = d.f6259a.b(aVar.b(f6), aVar2.b(f6), f5);
        }
        return new c(f6251b, fArr2);
    }

    private final a c(float f5) {
        return (a) f6252c.c(d(f5));
    }

    private final int d(float f5) {
        return (int) (f5 * 100.0f);
    }

    private final float e(int i5) {
        return i5 / 100.0f;
    }

    private final void g(float f5, a aVar) {
        synchronized (f6253d) {
            d1 d1VarClone = f6252c.clone();
            f6250a.h(d1VarClone, f5, aVar);
            f6252c = d1VarClone;
            x xVar = x.f2830a;
        }
    }

    private final void h(d1 d1Var, float f5, a aVar) {
        d1Var.f(d(f5), aVar);
    }

    public final a b(float f5) {
        a cVar;
        if (!f(f5)) {
            return null;
        }
        a aVarC = f6250a.c(f5);
        if (aVarC != null) {
            return aVarC;
        }
        int iD = f6252c.d(d(f5));
        if (iD >= 0) {
            return (a) f6252c.h(iD);
        }
        int i5 = -(iD + 1);
        int i6 = i5 - 1;
        float fE = 1.0f;
        if (i5 >= f6252c.g()) {
            c cVar2 = new c(new float[]{1.0f}, new float[]{f5});
            g(f5, cVar2);
            return cVar2;
        }
        if (i6 < 0) {
            float[] fArr = f6251b;
            cVar = new c(fArr, fArr);
        } else {
            fE = e(f6252c.e(i6));
            cVar = (a) f6252c.h(i6);
        }
        a aVarA = a(cVar, (a) f6252c.h(i5), d.f6259a.a(0.0f, 1.0f, fE, e(f6252c.e(i5)), f5));
        g(f5, aVarA);
        return aVarA;
    }

    public final boolean f(float f5) {
        return f5 >= 1.03f;
    }
}
