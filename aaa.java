public String convert(int n)
{
    String b = "";
    int r;
    While(n>0)
    {
        r  = n % 2;
        b = r + b;
        n = n / 2;
    }
    return b;
    }
}