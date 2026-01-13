package o1;

import java.text.CharacterIterator;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class c0 implements CharacterIterator {

    /* renamed from: m, reason: collision with root package name */
    private final CharSequence f3843m;

    /* renamed from: n, reason: collision with root package name */
    private final int f3844n;

    /* renamed from: o, reason: collision with root package name */
    private final int f3845o;

    /* renamed from: p, reason: collision with root package name */
    private int f3846p;

    public c0(CharSequence charSequence, int i5, int i6) {
        this.f3843m = charSequence;
        this.f3844n = i5;
        this.f3845o = i6;
        this.f3846p = i5;
    }

    @Override // java.text.CharacterIterator
    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public char current() {
        int i5 = this.f3846p;
        if (i5 == this.f3845o) {
            return (char) 65535;
        }
        return this.f3843m.charAt(i5);
    }

    @Override // java.text.CharacterIterator
    public char first() {
        this.f3846p = this.f3844n;
        return current();
    }

    @Override // java.text.CharacterIterator
    public int getBeginIndex() {
        return this.f3844n;
    }

    @Override // java.text.CharacterIterator
    public int getEndIndex() {
        return this.f3845o;
    }

    @Override // java.text.CharacterIterator
    public int getIndex() {
        return this.f3846p;
    }

    @Override // java.text.CharacterIterator
    public char last() {
        int i5 = this.f3844n;
        int i6 = this.f3845o;
        if (i5 == i6) {
            this.f3846p = i6;
            return (char) 65535;
        }
        int i7 = i6 - 1;
        this.f3846p = i7;
        return this.f3843m.charAt(i7);
    }

    @Override // java.text.CharacterIterator
    public char next() {
        int i5 = this.f3846p + 1;
        this.f3846p = i5;
        int i6 = this.f3845o;
        if (i5 < i6) {
            return this.f3843m.charAt(i5);
        }
        this.f3846p = i6;
        return (char) 65535;
    }

    @Override // java.text.CharacterIterator
    public char previous() {
        int i5 = this.f3846p;
        if (i5 <= this.f3844n) {
            return (char) 65535;
        }
        int i6 = i5 - 1;
        this.f3846p = i6;
        return this.f3843m.charAt(i6);
    }

    @Override // java.text.CharacterIterator
    public char setIndex(int i5) {
        int i6 = this.f3844n;
        if (i5 > this.f3845o || i6 > i5) {
            throw new IllegalArgumentException("invalid position");
        }
        this.f3846p = i5;
        return current();
    }
}
