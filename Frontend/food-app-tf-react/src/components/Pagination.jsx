import { Button } from "./ui/button";

export default function Pagination({
  totalPages,
  apiParams,
  setApiParams,
  currPage,
  setCurrPage,
}) {
  /** go to the previous page */
  const handlePrev = () => {
    if (currPage === 0) return;                 // already on first page
    const newPage = currPage - 1;
    setCurrPage(newPage);
    setApiParams((prev) => ({ ...prev, page: newPage }));
  };

  /** go to the next page */
  const handleNext = () => {
    if (currPage === totalPages) return;        // already on last page
    const newPage = currPage + 1;
    setCurrPage(newPage);
    setApiParams((prev) => ({ ...prev, page: newPage }));
  };

  return (
    <div className="flex justify-center gap-4 py-4">
      <Button onClick={handlePrev} disabled={currPage === 0}>
        Prev
      </Button>

      <span className="px-4 py-2 font-semibold">
        Page {currPage+1}/{totalPages}
      </span>

      <Button onClick={handleNext} disabled={currPage+1 === totalPages}>
        Next
      </Button>
    </div>
  );
}
