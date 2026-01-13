package h3;

import java.io.Serializable;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class j implements i, Serializable {

    /* renamed from: d, reason: collision with root package name */
    public static final j f1457d = new j();

    @Override // h3.i
    public final g c(h hVar) {
        p3.g.e(hVar, "key");
        return null;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // h3.i
    public final i q(h hVar) {
        p3.g.e(hVar, "key");
        return this;
    }

    @Override // h3.i
    public final i t(i iVar) {
        p3.g.e(iVar, "context");
        return iVar;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }

    @Override // h3.i
    public final Object s(Object obj, o3.e eVar) {
        return obj;
    }
}
