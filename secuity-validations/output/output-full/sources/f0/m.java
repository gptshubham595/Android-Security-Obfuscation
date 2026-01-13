package f0;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class m implements Iterable, q3.a {

    /* renamed from: h, reason: collision with root package name */
    public static final m f1197h = new m(0, 0, 0, null);

    /* renamed from: d, reason: collision with root package name */
    public final long f1198d;

    /* renamed from: e, reason: collision with root package name */
    public final long f1199e;

    /* renamed from: f, reason: collision with root package name */
    public final long f1200f;

    /* renamed from: g, reason: collision with root package name */
    public final long[] f1201g;

    public m(long j4, long j5, long j6, long[] jArr) {
        this.f1198d = j4;
        this.f1199e = j5;
        this.f1200f = j6;
        this.f1201g = jArr;
    }

    public final m a(m mVar) {
        m mVarB;
        long j4;
        long[] jArr;
        m mVar2 = f1197h;
        if (mVar == mVar2) {
            return this;
        }
        if (this == mVar2) {
            return mVar2;
        }
        long j5 = mVar.f1200f;
        long j6 = mVar.f1200f;
        long[] jArr2 = mVar.f1201g;
        long j7 = mVar.f1199e;
        long j8 = mVar.f1198d;
        long j9 = this.f1200f;
        if (j5 == j9 && jArr2 == (jArr = this.f1201g)) {
            return new m(this.f1198d & (~j8), this.f1199e & (~j7), j9, jArr);
        }
        if (jArr2 != null) {
            mVarB = this;
            for (long j10 : jArr2) {
                mVarB = mVarB.b(j10);
            }
        } else {
            mVarB = this;
        }
        long j11 = 0;
        if (j7 != 0) {
            int i4 = 0;
            while (i4 < 64) {
                if (((1 << i4) & j7) != j11) {
                    j4 = j11;
                    mVarB = mVarB.b(i4 + j6);
                } else {
                    j4 = j11;
                }
                i4++;
                j11 = j4;
            }
        }
        long j12 = j11;
        if (j8 != j12) {
            for (int i5 = 0; i5 < 64; i5++) {
                if (((1 << i5) & j8) != j12) {
                    mVarB = mVarB.b(i5 + j6 + 64);
                }
            }
        }
        return mVarB;
    }

    public final m b(long j4) {
        long[] jArr;
        int iC;
        long[] jArr2;
        long j5 = j4 - this.f1200f;
        long j6 = 0;
        if (p3.g.g(j5, j6) >= 0 && p3.g.g(j5, 64) < 0) {
            long j7 = 1 << ((int) j5);
            long j8 = this.f1199e;
            if ((j8 & j7) != 0) {
                return new m(this.f1198d, j8 & (~j7), this.f1200f, this.f1201g);
            }
        } else if (p3.g.g(j5, 64) >= 0 && p3.g.g(j5, 128) < 0) {
            long j9 = 1 << (((int) j5) - 64);
            long j10 = this.f1198d;
            if ((j10 & j9) != 0) {
                return new m(j10 & (~j9), this.f1199e, this.f1200f, this.f1201g);
            }
        } else if (p3.g.g(j5, j6) < 0 && (jArr = this.f1201g) != null && (iC = v.c(jArr, j4)) >= 0) {
            int length = jArr.length;
            int i4 = length - 1;
            if (i4 == 0) {
                jArr2 = null;
            } else {
                long[] jArr3 = new long[i4];
                if (iC > 0) {
                    e3.l.O(jArr, jArr3, 0, 0, iC);
                }
                if (iC < i4) {
                    e3.l.O(jArr, jArr3, iC, iC + 1, length);
                }
                jArr2 = jArr3;
            }
            return new m(this.f1198d, this.f1199e, this.f1200f, jArr2);
        }
        return this;
    }

    public final boolean c(long j4) {
        long[] jArr;
        long j5 = j4 - this.f1200f;
        long j6 = 0;
        return (p3.g.g(j5, j6) < 0 || p3.g.g(j5, (long) 64) >= 0) ? (p3.g.g(j5, (long) 64) < 0 || p3.g.g(j5, (long) 128) >= 0) ? p3.g.g(j5, j6) <= 0 && (jArr = this.f1201g) != null && v.c(jArr, j4) >= 0 : ((1 << (((int) j5) - 64)) & this.f1198d) != 0 : ((1 << ((int) j5)) & this.f1199e) != 0;
    }

    public final m d(m mVar) {
        m mVarE;
        m mVarE2;
        long[] jArr;
        m mVar2 = f1197h;
        if (mVar == mVar2) {
            return this;
        }
        if (this == mVar2) {
            return mVar;
        }
        long j4 = mVar.f1200f;
        long j5 = mVar.f1200f;
        long[] jArr2 = mVar.f1201g;
        long j6 = mVar.f1199e;
        long j7 = mVar.f1198d;
        long j8 = this.f1200f;
        long j9 = this.f1199e;
        long j10 = this.f1198d;
        if (j4 == j8 && jArr2 == (jArr = this.f1201g)) {
            return new m(j10 | j7, j9 | j6, j8, jArr);
        }
        int i4 = 0;
        long[] jArr3 = this.f1201g;
        if (jArr3 != null) {
            if (jArr2 != null) {
                mVarE = this;
                for (long j11 : jArr2) {
                    mVarE = mVarE.e(j11);
                }
            } else {
                mVarE = this;
            }
            if (j6 != 0) {
                for (int i5 = 0; i5 < 64; i5++) {
                    if (((1 << i5) & j6) != 0) {
                        mVarE = mVarE.e(i5 + j5);
                    }
                }
            }
            if (j7 != 0) {
                while (i4 < 64) {
                    if (((1 << i4) & j7) != 0) {
                        mVarE = mVarE.e(i4 + j5 + 64);
                    }
                    i4++;
                }
            }
            return mVarE;
        }
        if (jArr3 != null) {
            mVarE2 = mVar;
            for (long j12 : jArr3) {
                mVarE2 = mVarE2.e(j12);
            }
        } else {
            mVarE2 = mVar;
        }
        long j13 = this.f1200f;
        if (j9 != 0) {
            for (int i6 = 0; i6 < 64; i6++) {
                if (((1 << i6) & j9) != 0) {
                    mVarE2 = mVarE2.e(i6 + j13);
                }
            }
        }
        if (j10 != 0) {
            while (i4 < 64) {
                if (((1 << i4) & j10) != 0) {
                    mVarE2 = mVarE2.e(i4 + j13 + 64);
                }
                i4++;
            }
        }
        return mVarE2;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final f0.m e(long r30) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.m.e(long):f0.m");
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return o1.b.o(new l(this, null));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" [");
        ArrayList arrayList = new ArrayList(e3.o.V(this));
        Iterator it = iterator();
        while (true) {
            u3.e eVar = (u3.e) it;
            if (!eVar.hasNext()) {
                break;
            }
            arrayList.add(String.valueOf(((Number) eVar.next()).longValue()));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int size = arrayList.size();
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            Object obj = arrayList.get(i5);
            i4++;
            if (i4 > 1) {
                sb2.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb2.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb2.append(((Character) obj).charValue());
            } else {
                sb2.append((CharSequence) obj.toString());
            }
        }
        sb2.append((CharSequence) "");
        sb.append(sb2.toString());
        sb.append(']');
        return sb.toString();
    }
}
