package w3;

import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class v0 extends a1 {

    /* renamed from: g, reason: collision with root package name */
    public final h3.d f3729g;

    public v0(h3.i iVar, o3.e eVar) {
        super(iVar, false);
        this.f3729g = r3.a.n(this, this, eVar);
    }

    @Override // w3.u0
    public final void R() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            b4.a.h(r3.a.D(this.f3729g), d3.n.f1059a);
        } catch (Throwable th) {
            n(r3.a.o(th));
            throw th;
        }
    }
}
