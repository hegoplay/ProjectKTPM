import React from 'react';

export function Carousel({ children, className }: { children: React.ReactNode; className?: string }) {
  return <div className={`overflow-hidden ${className}`}>{children}</div>;
}

export function CarouselContent({ children }: { children: React.ReactNode }) {
  return <div className="flex space-x-4">{children}</div>;
}

export function CarouselItem({ children, className }: { children: React.ReactNode; className?: string }) {
  return <div className={`flex-shrink-0 w-full sm:w-auto ${className}`}>{children}</div>;
}
