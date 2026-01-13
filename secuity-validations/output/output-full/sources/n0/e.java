package n0;

import android.os.Build;
import b1.d1;
import b1.k0;
import com.example.sample.R;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e implements n {

    /* renamed from: f, reason: collision with root package name */
    public static boolean f2254f = true;

    /* renamed from: a, reason: collision with root package name */
    public boolean f2255a;

    /* renamed from: b, reason: collision with root package name */
    public Object f2256b;

    /* renamed from: c, reason: collision with root package name */
    public Object f2257c;

    /* renamed from: d, reason: collision with root package name */
    public Object f2258d;

    /* renamed from: e, reason: collision with root package name */
    public Object f2259e;

    @Override // n0.n
    public q0.b a() {
        q0.d iVar;
        q0.b bVar;
        synchronized (this.f2257c) {
            try {
                c1.w wVar = (c1.w) this.f2256b;
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 29) {
                    wVar.getUniqueDrawingId();
                }
                if (i4 >= 29) {
                    iVar = new q0.g();
                } else if (f2254f) {
                    try {
                        iVar = new q0.e((c1.w) this.f2256b, new k(), new p0.b());
                    } catch (Throwable unused) {
                        f2254f = false;
                        iVar = new q0.i(c((c1.w) this.f2256b));
                    }
                } else {
                    iVar = new q0.i(c((c1.w) this.f2256b));
                }
                bVar = new q0.b(iVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    @Override // n0.n
    public void b(q0.b bVar) {
        synchronized (this.f2257c) {
            if (!bVar.f2561s) {
                bVar.f2561s = true;
                bVar.b();
            }
        }
    }

    public r0.a c(c1.w wVar) {
        r0.b bVar = (r0.b) this.f2258d;
        if (bVar != null) {
            return bVar;
        }
        r0.b bVar2 = new r0.b(wVar.getContext());
        bVar2.setClipChildren(false);
        bVar2.setClipToPadding(false);
        bVar2.setTag(R.id.hide_graphics_layer_in_inspector_tag, Boolean.TRUE);
        wVar.addView(bVar2, -1);
        this.f2258d = bVar2;
        return bVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int d(d1 d1Var, c1.w wVar, boolean z4) {
        Object[] objArr;
        int i4;
        int i5;
        v0.b bVar = (v0.b) this.f2257c;
        b1.q qVar = (b1.q) this.f2259e;
        if (this.f2255a) {
            return 0;
        }
        try {
            this.f2255a = true;
            d1 d1VarJ = ((a1.d) this.f2258d).j(d1Var, wVar);
            i.p pVar = (i.p) d1VarJ.f334e;
            int iC = pVar.c();
            for (int i6 = 0; i6 < iC; i6++) {
                v0.j jVar = (v0.j) pVar.d(i6);
                if (!jVar.f3486d && !jVar.f3490h) {
                }
                objArr = false;
                break;
            }
            objArr = true;
            int iC2 = pVar.c();
            for (int i7 = 0; i7 < iC2; i7++) {
                v0.j jVar2 = (v0.j) pVar.d(i7);
                if (objArr != false || o.d.f(jVar2)) {
                    ((k0) this.f2256b).x(jVar2.f3485c, (b1.q) this.f2259e, jVar2.f3491i, true);
                    if (!qVar.f490d.g()) {
                        bVar.a(jVar2.f3483a, qVar, o.d.f(jVar2));
                        qVar.clear();
                    }
                }
            }
            boolean zB = bVar.b(d1VarJ, z4);
            int iC3 = pVar.c();
            int i8 = 0;
            while (true) {
                if (i8 >= iC3) {
                    i4 = 0;
                    break;
                }
                v0.j jVar3 = (v0.j) pVar.d(i8);
                if (!m0.b.a(m0.b.b(jVar3.f3485c, jVar3.f3489g), 0L) && jVar3.a()) {
                    i4 = 1;
                    break;
                }
                i8++;
            }
            int iC4 = pVar.c();
            int i9 = 0;
            while (true) {
                if (i9 >= iC4) {
                    i5 = 0;
                    break;
                }
                if (((v0.j) pVar.d(i9)).a()) {
                    i5 = 1;
                    break;
                }
                i9++;
            }
            int i10 = (zB ? 1 : 0) | (i4 << 1) | (i5 << 2);
            this.f2255a = false;
            return i10;
        } catch (Throwable th) {
            this.f2255a = false;
            throw th;
        }
    }
}
