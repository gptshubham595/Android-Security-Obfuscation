package h;

import androidx.lifecycle.t;
import androidx.lifecycle.v;
import java.util.Map;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class c implements Map.Entry {

    /* renamed from: d, reason: collision with root package name */
    public final Object f1326d;

    /* renamed from: e, reason: collision with root package name */
    public final v f1327e;

    /* renamed from: f, reason: collision with root package name */
    public c f1328f;

    /* renamed from: g, reason: collision with root package name */
    public c f1329g;

    public c(t tVar, v vVar) {
        this.f1326d = tVar;
        this.f1327e = vVar;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f1326d.equals(cVar.f1326d) && this.f1327e.equals(cVar.f1327e);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f1326d;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f1327e;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f1326d.hashCode() ^ this.f1327e.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f1326d + "=" + this.f1327e;
    }
}
