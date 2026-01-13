package androidx.lifecycle;

import b1.d1;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class h implements s {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f192d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final Object f193e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f194f;

    public h(f fVar, s sVar) {
        p3.g.e(fVar, "defaultLifecycleObserver");
        this.f193e = fVar;
        this.f194f = sVar;
    }

    @Override // androidx.lifecycle.s
    public final void b(u uVar, o oVar) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        switch (this.f192d) {
            case 0:
                f fVar = (f) this.f193e;
                switch (g.f189a[oVar.ordinal()]) {
                    case 1:
                        fVar.getClass();
                        break;
                    case 2:
                        fVar.d(uVar);
                        break;
                    case 3:
                        fVar.a(uVar);
                        break;
                    case 4:
                        fVar.getClass();
                        break;
                    case 5:
                        fVar.c(uVar);
                        break;
                    case 6:
                        fVar.getClass();
                        break;
                    case 7:
                        throw new IllegalArgumentException("ON_ANY must not been send by anybody");
                    default:
                        throw new d3.d();
                }
                s sVar = (s) this.f194f;
                if (sVar != null) {
                    sVar.b(uVar, oVar);
                    return;
                }
                return;
            case 1:
                if (oVar == o.ON_START) {
                    ((w) this.f193e).f(this);
                    ((d1) this.f194f).m();
                    return;
                }
                return;
            default:
                HashMap map = ((b) this.f194f).f171a;
                List list = (List) map.get(oVar);
                Object obj = this.f193e;
                b.a(list, uVar, oVar, obj);
                b.a((List) map.get(o.ON_ANY), uVar, oVar, obj);
                return;
        }
    }

    public h(t tVar) {
        this.f193e = tVar;
        d dVar = d.f184c;
        Class<?> cls = tVar.getClass();
        b bVar = (b) dVar.f185a.get(cls);
        this.f194f = bVar == null ? dVar.a(cls, null) : bVar;
    }

    public h(w wVar, d1 d1Var) {
        this.f193e = wVar;
        this.f194f = d1Var;
    }
}
