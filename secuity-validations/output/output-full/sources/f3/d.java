package f3;

import java.util.Map;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d implements Map.Entry, q3.a {

    /* renamed from: d, reason: collision with root package name */
    public final f f1277d;

    /* renamed from: e, reason: collision with root package name */
    public final int f1278e;

    public d(f fVar, int i4) {
        p3.g.e(fVar, "map");
        this.f1277d = fVar;
        this.f1278e = i4;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return p3.g.a(entry.getKey(), getKey()) && p3.g.a(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f1277d.f1284d[this.f1278e];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        Object[] objArr = this.f1277d.f1285e;
        p3.g.b(objArr);
        return objArr[this.f1278e];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        int iHashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return iHashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        f fVar = this.f1277d;
        fVar.b();
        Object[] objArr = fVar.f1285e;
        if (objArr == null) {
            int length = fVar.f1284d.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            objArr = new Object[length];
            fVar.f1285e = objArr;
        }
        int i4 = this.f1278e;
        Object obj2 = objArr[i4];
        objArr[i4] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
