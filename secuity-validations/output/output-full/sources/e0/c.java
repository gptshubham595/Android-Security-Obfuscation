package e0;

import g0.f;
import v.o2;
import v.s;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final /* synthetic */ class c implements o3.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1110d;

    @Override // o3.a
    public final Object a() {
        switch (this.f1110d) {
            case 0:
                o2 o2Var = d.f1111a;
                return null;
            case 1:
                o2 o2Var2 = g0.d.f1308a;
                return null;
            case 2:
                o2 o2Var3 = f.f1310a;
                return null;
            case 3:
                throw new IllegalStateException("CompositionLocal LocalLifecycleOwner not present");
            case 4:
                throw null;
            case 5:
                s.d("Unexpected call to default provider");
                throw new d3.d();
            default:
                throw new IllegalStateException("CompositionLocal LocalSavedStateRegistryOwner not present");
        }
    }
}
