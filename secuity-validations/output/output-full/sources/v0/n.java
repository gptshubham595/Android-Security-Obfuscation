package v0;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final /* synthetic */ class n implements PointerInputEventHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j3.i f3513a;

    /* JADX WARN: Multi-variable type inference failed */
    public n(o3.e eVar) {
        this.f3513a = (j3.i) eVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof PointerInputEventHandler) || !(obj instanceof n)) {
            return false;
        }
        return this.f3513a.equals(((n) obj).f3513a);
    }

    public final int hashCode() {
        return this.f3513a.hashCode();
    }
}
