package d0;

import v.m1;
import v.o1;
import v.q2;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class j extends a0.c implements m1 {

    /* renamed from: g, reason: collision with root package name */
    public static final j f1031g = new j(a0.n.f25e, 0);

    public final j b(o1 o1Var, q2 q2Var) {
        a0.m mVarU = this.f6d.u(o1Var.hashCode(), 0, o1Var, q2Var);
        return mVarU == null ? this : new j((a0.n) mVarU.f24b, this.f7e + mVarU.f23a);
    }

    @Override // a0.c, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof o1) {
            return super.containsKey((o1) obj);
        }
        return false;
    }

    @Override // e3.f, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof q2) {
            return super.containsValue((q2) obj);
        }
        return false;
    }

    @Override // a0.c, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof o1) {
            return (q2) super.get((o1) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof o1) ? obj2 : (q2) super.getOrDefault((o1) obj, (q2) obj2);
    }
}
