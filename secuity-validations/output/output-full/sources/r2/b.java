package r2;

import java.util.LinkedHashMap;
import p3.g;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f2654a = new LinkedHashMap();

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return g.a(this.f2654a, ((b) obj).f2654a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2654a.hashCode();
    }

    public final String toString() {
        return "CreationExtras(extras=" + this.f2654a + ')';
    }
}
