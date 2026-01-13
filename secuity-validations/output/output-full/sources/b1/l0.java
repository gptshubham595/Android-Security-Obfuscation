package b1;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class l0 {

    /* renamed from: a, reason: collision with root package name */
    public final z0.d0 f440a;

    /* renamed from: c, reason: collision with root package name */
    public boolean f442c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f443d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f444e;

    /* renamed from: f, reason: collision with root package name */
    public b f445f;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f447h;

    /* renamed from: b, reason: collision with root package name */
    public boolean f441b = true;

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f446g = new HashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public l0(b bVar, int i4) {
        this.f447h = i4;
        this.f440a = (z0.d0) bVar;
    }

    /* JADX WARN: Type inference failed for: r12v5, types: [o3.e, p3.f] */
    /* JADX WARN: Type inference failed for: r3v5, types: [b1.b, z0.d0] */
    public static final void a(l0 l0Var, z0.h hVar, int i4, k1 k1Var) {
        HashMap map = l0Var.f446g;
        float f4 = i4;
        long jFloatToRawIntBits = Float.floatToRawIntBits(f4) << 32;
        long jFloatToRawIntBits2 = Float.floatToRawIntBits(f4) & 4294967295L;
        while (true) {
            long jN0 = jFloatToRawIntBits | jFloatToRawIntBits2;
            do {
                switch (l0Var.f447h) {
                    case 0:
                        n0.w wVar = k1.L;
                        jN0 = k1Var.N0(jN0);
                        break;
                    default:
                        s0 s0VarQ0 = k1Var.q0();
                        p3.g.b(s0VarQ0);
                        long j4 = s0VarQ0.f508r;
                        jN0 = m0.b.c((Float.floatToRawIntBits((int) (j4 & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j4 >> 32)) << 32), jN0);
                        break;
                }
                k1Var = k1Var.f430s;
                p3.g.b(k1Var);
                if (k1Var.equals(l0Var.f440a.E())) {
                    int iRound = Math.round(hVar instanceof z0.h ? Float.intBitsToFloat((int) (jN0 & 4294967295L)) : Float.intBitsToFloat((int) (jN0 >> 32)));
                    if (map.containsKey(hVar)) {
                        p3.g.e(map, "<this>");
                        Object obj = map.get(hVar);
                        if (obj == null && !map.containsKey(hVar)) {
                            throw new NoSuchElementException("Key " + hVar + " is missing in the map.");
                        }
                        int iIntValue = ((Number) obj).intValue();
                        z0.h hVar2 = z0.c.f3850a;
                        iRound = ((Number) hVar.f3867a.g(Integer.valueOf(iIntValue), Integer.valueOf(iRound))).intValue();
                    }
                    map.put(hVar, Integer.valueOf(iRound));
                    return;
                }
            } while (!l0Var.b(k1Var).containsKey(hVar));
            float fC = l0Var.c(k1Var, hVar);
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(fC);
            long jFloatToRawIntBits4 = Float.floatToRawIntBits(fC);
            jFloatToRawIntBits = jFloatToRawIntBits3 << 32;
            jFloatToRawIntBits2 = jFloatToRawIntBits4 & 4294967295L;
        }
    }

    public final Map b(k1 k1Var) {
        switch (this.f447h) {
            case 0:
                return k1Var.a0().a();
            default:
                s0 s0VarQ0 = k1Var.q0();
                p3.g.b(s0VarQ0);
                return s0VarQ0.a0().a();
        }
    }

    public final int c(k1 k1Var, z0.h hVar) {
        switch (this.f447h) {
            case 0:
                return k1Var.V(hVar);
            default:
                s0 s0VarQ0 = k1Var.q0();
                p3.g.b(s0VarQ0);
                return s0VarQ0.V(hVar);
        }
    }

    public final boolean d() {
        return this.f442c || this.f443d || this.f444e;
    }

    public final boolean e() {
        h();
        return this.f445f != null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [b1.b, z0.d0] */
    public final void f() {
        this.f441b = true;
        ?? r02 = this.f440a;
        b bVarE = r02.e();
        if (bVarE == null) {
            return;
        }
        if (this.f442c) {
            bVarE.requestLayout();
        }
        if (this.f443d) {
            r02.F();
        }
        if (this.f444e) {
            r02.requestLayout();
        }
        bVarE.a().f();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [b1.b, z0.d0] */
    public final void g() {
        HashMap map = this.f446g;
        map.clear();
        a aVar = new a(0, this);
        ?? r22 = this.f440a;
        r22.p(aVar);
        map.putAll(b(r22.E()));
        this.f441b = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    /* JADX WARN: Type inference failed for: r1v0, types: [b1.b, z0.d0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h() {
        /*
            r2 = this;
            boolean r0 = r2.d()
            z0.d0 r1 = r2.f440a
            if (r0 == 0) goto L9
            goto L51
        L9:
            b1.b r0 = r1.e()
            if (r0 != 0) goto L10
            goto L53
        L10:
            b1.l0 r0 = r0.a()
            b1.b r1 = r0.f445f
            if (r1 == 0) goto L23
            b1.l0 r0 = r1.a()
            boolean r0 = r0.d()
            if (r0 == 0) goto L23
            goto L51
        L23:
            b1.b r0 = r2.f445f
            if (r0 == 0) goto L53
            b1.l0 r1 = r0.a()
            boolean r1 = r1.d()
            if (r1 == 0) goto L32
            goto L53
        L32:
            b1.b r1 = r0.e()
            if (r1 == 0) goto L41
            b1.l0 r1 = r1.a()
            if (r1 == 0) goto L41
            r1.h()
        L41:
            b1.b r0 = r0.e()
            if (r0 == 0) goto L50
            b1.l0 r0 = r0.a()
            if (r0 == 0) goto L50
            b1.b r1 = r0.f445f
            goto L51
        L50:
            r1 = 0
        L51:
            r2.f445f = r1
        L53:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.l0.h():void");
    }
}
